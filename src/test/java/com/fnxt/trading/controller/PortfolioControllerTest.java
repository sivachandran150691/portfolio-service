package com.fnxt.trading.controller;

import com.fnxt.trading.dto.PortfolioResponse;
import com.fnxt.trading.service.OverlapService;
import com.fnxt.trading.service.PortfolioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PortfolioController.class)
class PortfolioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PortfolioService portfolioService;

    @MockBean
    private OverlapService overlapService;

    // TEST GET PORTFOLIO
    @Test
    void testGetPortfolio() throws Exception {

        PortfolioResponse response = new PortfolioResponse(
                "T1",
                Map.of("AAPL", 100),
                Map.of("TECH", 100)
        );

        when(portfolioService.getPortfolioResponse("T1")).thenReturn(response);

        mockMvc.perform(get("/portfolio/T1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.traderId").value("T1"))
                .andExpect(jsonPath("$.positions.AAPL").value(100))
                .andExpect(jsonPath("$.sectorBreakdown.TECH").value(100));
    }

    //  TEST OVERLAP
    @Test
    void testOverlap() throws Exception {

        var overlapResponse = new com.fnxt.trading.dto.OverlapResponse(
                List.of(new com.fnxt.trading.dto.OverlapItem("TECH_HEAVY", "75.00%")),
                "TECH_HEAVY",
                "HIGH"
        );

        when(overlapService.calculate("T1")).thenReturn(overlapResponse);

        mockMvc.perform(get("/portfolio/T1/overlap"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.dominantBasket").value("TECH_HEAVY"))
                .andExpect(jsonPath("$.riskFlag").value("HIGH"));
    }
}