package com.fnxt.trading.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fnxt.trading.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    long countByTraderIdAndStatus(String traderId, String status);
}
