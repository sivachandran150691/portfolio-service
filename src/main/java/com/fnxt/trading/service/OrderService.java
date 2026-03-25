package com.fnxt.trading.service;

import com.fnxt.trading.dto.OrderRequest;
import com.fnxt.trading.entity.Order;
import com.fnxt.trading.entity.Portfolio;
import com.fnxt.trading.exception.BusinessException;
import com.fnxt.trading.exception.ResourceNotFoundException;
import com.fnxt.trading.repository.OrderRepository;
import com.fnxt.trading.repository.PortfolioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final PortfolioRepository portfolioRepo;
    private final PortfolioService portfolioService;

    //  PLACE ORDER
    public void placeOrder(OrderRequest req) {

        
        Order order = new Order();
        order.setTraderId(req.getTraderId());
        order.setStock(req.getStock());
        order.setSector(req.getSector());
        order.setQuantity(req.getQuantity());
        order.setSide(req.getSide());

        // Rule 1: Max 3 pending
        long count = orderRepo.countByTraderIdAndStatus(order.getTraderId(), "PENDING");

        if (count >= 3) {
            throw new BusinessException("Max 3 pending orders allowed");
        }

        // Rule 2: SELL validation
        if ("SELL".equalsIgnoreCase(order.getSide())) {

            Portfolio p = portfolioRepo
                    .findByTraderIdAndStock(order.getTraderId(), order.getStock())
                    .orElse(null);

            if (p == null || p.getQuantity() < order.getQuantity()) {
                throw new BusinessException("Not enough shares to SELL");
            }
        }

        order.setStatus("PENDING");
        orderRepo.save(order);
    }

    //  FILL ORDER
    @Transactional
    public void fillOrder(Long orderId) {

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (!"PENDING".equals(order.getStatus())) {
            throw new BusinessException("Only PENDING orders can be filled");
        }

        if ("BUY".equalsIgnoreCase(order.getSide())) {
            portfolioService.addStock(order);
        } else {
            portfolioService.reduceStock(order);
        }

        order.setStatus("FILLED");
        orderRepo.save(order);
    }

    //  CANCEL ORDER
    public void cancelOrder(Long id) {

        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (!"PENDING".equals(order.getStatus())) {
            throw new BusinessException("Only PENDING orders can be cancelled");
        }

        order.setStatus("CANCELLED");
        orderRepo.save(order);
    }
}