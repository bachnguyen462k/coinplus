package com.crypto.service;

import com.crypto.entity.Coin;
import com.crypto.entity.CoinPrice;
import com.crypto.entity.PriceHistory;
import com.crypto.repository.CoinPriceRepository;
import com.crypto.repository.CoinRepository;
import com.crypto.repository.PriceHistoryRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class CoinPriceSyncService {

    private final CoinRepository coinRepository;
    private final CoinPriceRepository coinPriceRepository;
    private final PriceHistoryRepository priceHistoryRepository;

    @Value("${app.sync.api-url}")
    private String apiUrl;

    private final RestClient restClient = RestClient.create();

    @Scheduled(fixedRateString = "${app.sync.interval}", initialDelay = 10000)
    @Transactional
    @CacheEvict(value = { "topCoins", "coinDetail" }, allEntries = true)
    public void syncCoinPrices() {
        log.info("Starting coin price sync...");

        // Demo: Hardcoded List of CoinGecko IDs to sync. In real app, fetch from DB.
        String ids = "bitcoin,ethereum,binancecoin,solana,ripple";

        try {
            String url = apiUrl + "/simple/price?ids=" + ids
                    + "&vs_currencies=usd,vnd&include_market_cap=true&include_24hr_vol=true&include_24hr_change=true";

            // Raw JSON response
            JsonNode response = restClient.get()
                    .uri(url)
                    .retrieve()
                    .body(JsonNode.class);

            if (response != null) {
                response.fields().forEachRemaining(entry -> {
                    String coinId = entry.getKey();
                    JsonNode data = entry.getValue();
                    updateCoinData(coinId, data);
                });
            }
            log.info("Coin price sync completed successfully.");
        } catch (Exception e) {
            log.error("Error syncing coin prices: {}", e.getMessage());
        }
    }

    private void updateCoinData(String coingeckoId, JsonNode data) {
        Optional<Coin> coinOpt = coinRepository.findByCoingeckoId(coingeckoId);
        if (coinOpt.isEmpty()) {
            log.warn("Coin not found for id: {}", coingeckoId);
            return;
        }

        Coin coin = coinOpt.get();
        CoinPrice price = coin.getCurrentPrice();
        if (price == null) {
            price = new CoinPrice();
            price.setCoin(coin);
        }

        price.setPriceUsd(new BigDecimal(data.get("usd").asText()));
        price.setPriceVnd(new BigDecimal(data.get("vnd").asText()));
        price.setMarketCap(new BigDecimal(data.get("usd_market_cap").asText()));
        price.setVolume24h(new BigDecimal(data.get("usd_24h_vol").asText()));
        price.setChange24h(data.get("usd_24h_change").asDouble());

        coinPriceRepository.save(price);

        // Save history (optional, maybe not every 30s in real prod, but for demo ok)
        PriceHistory history = new PriceHistory();
        history.setCoin(coin);
        history.setPrice(price.getPriceUsd());
        history.setTimestamp(LocalDateTime.now());
        priceHistoryRepository.save(history);
    }
}
