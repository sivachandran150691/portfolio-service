package com.fnxt.trading.entity;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioId implements Serializable {
    private String traderId;
    private String stock;
}