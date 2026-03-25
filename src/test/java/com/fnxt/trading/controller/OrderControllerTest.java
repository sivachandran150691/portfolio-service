package com.fnxt.trading.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fnxt.trading.dto.OrderRequest;
import com.fnxt.trading.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrderService orderService;

    //  TEST PLACE ORDER
    @Test
    void testPlaceOrder() throws Exception {

        OrderRequest req = new OrderRequest();
        req.setTraderId("T1");
        req.setStock("AAPL");
        req.setSector("TECH");
        req.setQuantity(10);
        req.setSide("BUY");

        doNothing().when(orderService).placeOrder(req);

        mockMvc.perform(post("/orders")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().string("Order placed successfully"));
    }

    //  TEST FILL ORDER
    @Test
    void testFillOrder() throws Exception {

        doNothing().when(orderService).fillOrder(1L);

        mockMvc.perform(post("/orders/1/fill"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order filled successfully"));
    }

    //  TEST CANCEL ORDER
    @Test
    void testCancelOrder() throws Exception {

        doNothing().when(orderService).cancelOrder(1L);

        mockMvc.perform(post("/orders/1/cancel"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order cancelled successfully"));
    }
    
    @Test
    void testPlaceOrderValidationFail() throws Exception {

        // Empty request → will fail validation
        OrderRequest req = new OrderRequest();

        mockMvc.perform(post("/orders")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }
}