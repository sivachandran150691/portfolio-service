package com.fnxt.trading.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "portfolio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@IdClass(PortfolioId.class)
public class Portfolio {

    @Id
    private String traderId;

    @Id
    private String stock;

    private String sector;
    private int quantity;
}