package com.fnxt.trading.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fnxt.trading.entity.Portfolio;
import com.fnxt.trading.entity.PortfolioId;

import java.util.List;
import java.util.Optional;

public interface PortfolioRepository extends JpaRepository<Portfolio, PortfolioId> {

    Optional<Portfolio> findByTraderIdAndStock(String traderId, String stock);

    List<Portfolio> findByTraderId(String traderId);
}