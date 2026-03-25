package com.fnxt.trading.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class OverlapResponse {

    private List<OverlapItem> overlaps;
    private String dominantBasket;
    private String riskFlag;
}