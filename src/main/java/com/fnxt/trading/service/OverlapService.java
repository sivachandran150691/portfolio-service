package com.fnxt.trading.service;

import com.fnxt.trading.dto.OverlapItem;
import com.fnxt.trading.dto.OverlapResponse;
import com.fnxt.trading.entity.Portfolio;
import com.fnxt.trading.repository.PortfolioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OverlapService {

    private final PortfolioRepository portfolioRepo;

    //  MAIN METHOD
    public OverlapResponse calculate(String traderId) {

        List<Portfolio> portfolioList = portfolioRepo.findByTraderId(traderId);

        // Extract stocks from portfolio
        Set<String> portfolioStocks = portfolioList.stream()
                .map(Portfolio::getStock)
                .collect(Collectors.toSet());

        // Basket definitions
        Map<String, Set<String>> baskets = getBaskets();

        List<OverlapItem> overlapItems = new ArrayList<>();

        double maxOverlap = 0;
        String dominantBasket = "";

        for (Map.Entry<String, Set<String>> entry : baskets.entrySet()) {

            String basketName = entry.getKey();
            Set<String> basketStocks = entry.getValue();

            double overlap = calculateOverlap(portfolioStocks, basketStocks);

            // Track max
            if (overlap > maxOverlap) {
                maxOverlap = overlap;
                dominantBasket = basketName;
            }

            overlapItems.add(new OverlapItem(
                    basketName,
                    String.format("%.2f%%", overlap)
            ));
        }

        String riskFlag = getRiskFlag(maxOverlap);

        return new OverlapResponse(overlapItems, dominantBasket, riskFlag);
    }

    //  PURE JAVA LOGIC 
    public double calculateOverlap(Set<String> portfolio, Set<String> basket) {

        Set<String> common = new HashSet<>(portfolio);
        common.retainAll(basket);

        int commonSize = common.size();

        if (portfolio.size() == 0) return 0;

        return (2.0 * commonSize / (portfolio.size() + basket.size())) * 100;
    }

    //  Basket Data
    private Map<String, Set<String>> getBaskets() {

        Map<String, Set<String>> baskets = new HashMap<>();

        baskets.put("TECH_HEAVY", Set.of("AAPL","MSFT","GOOGL","TSLA","NVDA"));
        baskets.put("FINANCE_HEAVY", Set.of("JPM","GS","BAC","MS","WFC"));
        baskets.put("BALANCED", Set.of("AAPL","JPM","XOM","JNJ","TSLA"));

        return baskets;
    }

    //  Risk Flag Logic
    private String getRiskFlag(double maxOverlap) {

        if (maxOverlap >= 60) return "HIGH";
        else if (maxOverlap >= 40) return "MEDIUM";
        else return "LOW";
    }
}