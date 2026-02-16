package com.crypto.service;

import com.crypto.dto.CoinDTO;
import com.crypto.mapper.CoinMapper;
import com.crypto.repository.CoinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CoinService {

    private final CoinRepository coinRepository;
    private final CoinMapper coinMapper;

    @Transactional(readOnly = true)
    @Cacheable(value = "topCoins", key = "#pageable.pageNumber + '-' + #pageable.sort.toString()")
    public java.util.List<CoinDTO> getTopCoinsList(Pageable pageable) {
        System.out.println("CoinService: Fetching top coins for page " + pageable.getPageNumber());
        return coinRepository.findAll(pageable)
                .map(coinMapper::toDto)
                .getContent();
    }

    @Transactional(readOnly = true)
    public Page<CoinDTO> getTopCoins(Pageable pageable) {
        return coinRepository.findAll(pageable)
                .map(coinMapper::toDto);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "coinDetail", key = "#slug")
    public CoinDTO getCoinBySlug(String slug) {
        return coinRepository.findBySlug(slug)
                .map(coinMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Coin not found"));
    }

    // For internal use or simple validation
    public boolean existsBySymbol(String symbol) {
        return coinRepository.findBySymbol(symbol).isPresent();
    }
}
