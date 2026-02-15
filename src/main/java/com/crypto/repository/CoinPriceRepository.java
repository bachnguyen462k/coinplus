package com.crypto.repository;

import com.crypto.entity.CoinPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CoinPriceRepository extends JpaRepository<CoinPrice, Long> {
    // Usually accessed via Coin entity, but can be useful
    Optional<CoinPrice> findByCoinId(Long coinId);
}
