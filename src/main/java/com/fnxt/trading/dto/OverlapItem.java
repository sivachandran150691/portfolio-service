package com.fnxt.trading.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OverlapItem {

    private String basket;
    private String overlap; 
}