package com.crypto.mapper;

import com.crypto.dto.CoinDTO;
import com.crypto.entity.Coin;
import com.crypto.entity.CoinPrice;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-17T16:25:56+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Homebrew)"
)
@Component
public class CoinMapperImpl implements CoinMapper {

    @Override
    public CoinDTO toDto(Coin coin) {
        if ( coin == null ) {
            return null;
        }

        CoinDTO coinDTO = new CoinDTO();

        coinDTO.setPriceUsd( coinCurrentPricePriceUsd( coin ) );
        coinDTO.setPriceVnd( coinCurrentPricePriceVnd( coin ) );
        coinDTO.setChange24h( coinCurrentPriceChange24h( coin ) );
        coinDTO.setMarketCap( coinCurrentPriceMarketCap( coin ) );
        coinDTO.setVolume24h( coinCurrentPriceVolume24h( coin ) );
        coinDTO.setId( coin.getId() );
        coinDTO.setName( coin.getName() );
        coinDTO.setSymbol( coin.getSymbol() );
        coinDTO.setSlug( coin.getSlug() );
        coinDTO.setLogoUrl( coin.getLogoUrl() );
        coinDTO.setDescription( coin.getDescription() );

        return coinDTO;
    }

    @Override
    public List<CoinDTO> toDtoList(List<Coin> coins) {
        if ( coins == null ) {
            return null;
        }

        List<CoinDTO> list = new ArrayList<CoinDTO>( coins.size() );
        for ( Coin coin : coins ) {
            list.add( toDto( coin ) );
        }

        return list;
    }

    private BigDecimal coinCurrentPricePriceUsd(Coin coin) {
        if ( coin == null ) {
            return null;
        }
        CoinPrice currentPrice = coin.getCurrentPrice();
        if ( currentPrice == null ) {
            return null;
        }
        BigDecimal priceUsd = currentPrice.getPriceUsd();
        if ( priceUsd == null ) {
            return null;
        }
        return priceUsd;
    }

    private BigDecimal coinCurrentPricePriceVnd(Coin coin) {
        if ( coin == null ) {
            return null;
        }
        CoinPrice currentPrice = coin.getCurrentPrice();
        if ( currentPrice == null ) {
            return null;
        }
        BigDecimal priceVnd = currentPrice.getPriceVnd();
        if ( priceVnd == null ) {
            return null;
        }
        return priceVnd;
    }

    private Double coinCurrentPriceChange24h(Coin coin) {
        if ( coin == null ) {
            return null;
        }
        CoinPrice currentPrice = coin.getCurrentPrice();
        if ( currentPrice == null ) {
            return null;
        }
        Double change24h = currentPrice.getChange24h();
        if ( change24h == null ) {
            return null;
        }
        return change24h;
    }

    private BigDecimal coinCurrentPriceMarketCap(Coin coin) {
        if ( coin == null ) {
            return null;
        }
        CoinPrice currentPrice = coin.getCurrentPrice();
        if ( currentPrice == null ) {
            return null;
        }
        BigDecimal marketCap = currentPrice.getMarketCap();
        if ( marketCap == null ) {
            return null;
        }
        return marketCap;
    }

    private BigDecimal coinCurrentPriceVolume24h(Coin coin) {
        if ( coin == null ) {
            return null;
        }
        CoinPrice currentPrice = coin.getCurrentPrice();
        if ( currentPrice == null ) {
            return null;
        }
        BigDecimal volume24h = currentPrice.getVolume24h();
        if ( volume24h == null ) {
            return null;
        }
        return volume24h;
    }
}
