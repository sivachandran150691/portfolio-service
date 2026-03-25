package com.fnxt.trading.dto;



import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OrderRequest {

    @NotBlank
    private String traderId;

    @NotBlank
    private String stock;

    @NotBlank
    private String sector;

    @Min(1)
    private int quantity;

    @NotBlank
    private String side; // BUY / SELL
}
