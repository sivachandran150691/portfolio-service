package com.fnxt.trading.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String traderId;
    private String stock;
    private String sector;
    private int quantity;

    private String side;   // BUY / SELL
    private String status; // PENDING / FILLED / CANCELLED
}