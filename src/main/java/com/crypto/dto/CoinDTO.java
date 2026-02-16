package com.crypto.dto;

import java.io.Serializable;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class CoinDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String name;
    private String symbol;
    private String slug;
    private String logoUrl;
    private String description;

    // Flattened price data
    private BigDecimal priceUsd;
    private BigDecimal priceVnd;
    private Double change24h;
    private BigDecimal marketCap;
    private BigDecimal volume24h;
}
