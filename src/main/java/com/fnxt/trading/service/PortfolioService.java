package com.fnxt.trading.service;

import com.fnxt.trading.dto.AddPortfolioRequest;
import com.fnxt.trading.dto.PortfolioResponse;
import com.fnxt.trading.entity.Order;
import com.fnxt.trading.entity.Portfolio;
import com.fnxt.trading.exception.ResourceNotFoundException;
import com.fnxt.trading.repository.PortfolioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PortfolioService {

    private final PortfolioRepository repo;

    // ADD STOCK (BUY)
    public void addStock(Order order) {

        var existing = repo.findByTraderIdAndStock(order.getTraderId(), order.getStock());

        if (existing.isPresent()) {
            Portfolio p = existing.get();
            p.setQuantity(p.getQuantity() + order.getQuantity());
            repo.save(p);
        } else {
            repo.save(new Portfolio(
                    order.getTraderId(),
                    order.getStock(),
                    order.getSector(),
                    order.getQuantity()
            ));
        }
    }

    // REDUCE STOCK (SELL)
    public void reduceStock(Order order) {

        Portfolio p = repo.findByTraderIdAndStock(order.getTraderId(), order.getStock())
                .orElseThrow(() -> new ResourceNotFoundException("Stock not found in portfolio"));

        p.setQuantity(p.getQuantity() - order.getQuantity());

        if (p.getQuantity() == 0) {
            repo.delete(p);
        } else {
            repo.save(p);
        }
    }

    public List<Portfolio> getPortfolio(String traderId) {
        return repo.findByTraderId(traderId);
    }
    
    public PortfolioResponse getPortfolioResponse(String traderId) {

        List<Portfolio> list = repo.findByTraderId(traderId);

        Map<String, Integer> positions = new HashMap<>();
        Map<String, Integer> sectorMap = new HashMap<>();

        for (Portfolio p : list) {

            // positions
            positions.put(p.getStock(), p.getQuantity());

            // sector breakdown
            sectorMap.put(
                    p.getSector(),
                    sectorMap.getOrDefault(p.getSector(), 0) + p.getQuantity()
            );
        }

        return new PortfolioResponse(traderId, positions, sectorMap);
    }
    
    public void addManualStock(AddPortfolioRequest req) {

        var existing = repo.findByTraderIdAndStock(req.getTraderId(), req.getStock());

        if (existing.isPresent()) {
            Portfolio p = existing.get();
            p.setQuantity(p.getQuantity() + req.getQuantity());
            repo.save(p);
        } else {
            repo.save(new Portfolio(
                    req.getTraderId(),
                    req.getStock(),
                    req.getSector(),
                    req.getQuantity()
            ));
        }
    }
}