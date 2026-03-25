package com.fnxt.trading.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class PortfolioResponse {

    private String traderId;

    private Map<String, Integer> positions;

    private Map<String, Integer> sectorBreakdown;
}