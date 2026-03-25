package com.fnxt.trading.service;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.fnxt.trading.repository.PortfolioRepository;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OverlapServiceTest {

    @Test
    void testOverlapCalculation() {

        OverlapService service = new OverlapService(null);

        Set<String> portfolio = Set.of("AAPL", "TSLA", "NVDA");
        Set<String> basket = Set.of("AAPL","MSFT","GOOGL","TSLA","NVDA");

        double result = service.calculateOverlap(portfolio, basket);

        assertEquals(75.0, result);
    }
    
    @Test
    void testOverlap_EmptyPortfolio() {

        OverlapService service = new OverlapService(Mockito.mock(PortfolioRepository.class));

        double result = service.calculateOverlap(Set.of(), Set.of("AAPL"));

        assertEquals(0, result);
    }
}