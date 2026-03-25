package com.fnxt.trading.controller;

import com.fnxt.trading.dto.OrderRequest;
import com.fnxt.trading.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping
    public String placeOrder(@RequestBody @Valid OrderRequest request) {
        service.placeOrder(request);
        return "Order placed successfully";
    }

    @PostMapping("/{id}/fill")
    public String fill(@PathVariable Long id) {
        service.fillOrder(id);
        return "Order filled successfully";
    }

    @PostMapping("/{id}/cancel")
    public String cancel(@PathVariable Long id) {
        service.cancelOrder(id);
        return "Order cancelled successfully";
    }
}