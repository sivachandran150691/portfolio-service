package com.fnxt.trading.controller;

import com.fnxt.trading.dto.AddPortfolioRequest;
import com.fnxt.trading.dto.PortfolioResponse;
import com.fnxt.trading.service.OverlapService;
import com.fnxt.trading.service.PortfolioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/portfolio")
@RequiredArgsConstructor
public class PortfolioController {

    private final PortfolioService service;
    private final OverlapService overlapService;

    @GetMapping("/{traderId}")
    public PortfolioResponse getPortfolio(@PathVariable String traderId) {
        return service.getPortfolioResponse(traderId);
    }
    
    @GetMapping("/{traderId}/overlap")
    public Object getOverlap(@PathVariable String traderId) {
        return overlapService.calculate(traderId);
    }
    
    @PostMapping("/add")
    public String addStock(@RequestBody AddPortfolioRequest req) {
        service.addManualStock(req);
        return "Stock added";
    }
}