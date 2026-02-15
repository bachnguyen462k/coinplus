package com.crypto.mapper;

import com.crypto.dto.CoinDTO;
import com.crypto.entity.Coin;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CoinMapper {

    @Mapping(source = "currentPrice.priceUsd", target = "priceUsd")
    @Mapping(source = "currentPrice.priceVnd", target = "priceVnd")
    @Mapping(source = "currentPrice.change24h", target = "change24h")
    @Mapping(source = "currentPrice.marketCap", target = "marketCap")
    @Mapping(source = "currentPrice.volume24h", target = "volume24h")
    CoinDTO toDto(Coin coin);

    List<CoinDTO> toDtoList(List<Coin> coins);
}
