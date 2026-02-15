package com.crypto.repository;

import com.crypto.entity.Coin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CoinRepository extends JpaRepository<Coin, Long> {
    Optional<Coin> findBySlug(String slug);

    Optional<Coin> findBySymbol(String symbol);

    Optional<Coin> findByCoingeckoId(String coingeckoId);
}
