package com.fnxt.trading.service;

import com.fnxt.trading.dto.OrderRequest;
import com.fnxt.trading.entity.Order;
import com.fnxt.trading.entity.Portfolio;
import com.fnxt.trading.repository.OrderRepository;
import com.fnxt.trading.repository.PortfolioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepo;

    @Mock
    private PortfolioRepository portfolioRepo;

    @Mock
    private PortfolioService portfolioService;

    @InjectMocks
    private OrderService orderService;

    // TEST PLACE ORDER SUCCESS
    @Test
    void testPlaceOrderSuccess() {

        OrderRequest req = new OrderRequest();
        req.setTraderId("T1");
        req.setStock("AAPL");
        req.setSector("TECH");
        req.setQuantity(10);
        req.setSide("BUY");

        when(orderRepo.countByTraderIdAndStatus("T1", "PENDING")).thenReturn(0L);

        orderService.placeOrder(req);

        verify(orderRepo, times(1)).save(any(Order.class));
    }

    //  TEST MAX PENDING ERROR
    @Test
    void testPlaceOrder_MaxPending() {

        OrderRequest req = new OrderRequest();
        req.setTraderId("T1");
        req.setStock("AAPL");
        req.setSector("TECH");
        req.setQuantity(10);
        req.setSide("BUY");

        when(orderRepo.countByTraderIdAndStatus("T1", "PENDING")).thenReturn(3L);

        assertThrows(RuntimeException.class, () -> orderService.placeOrder(req));
    }

    //  TEST FILL NON PENDING
    @Test
    void testFillOrder_NotPending() {

        Order order = new Order();
        order.setStatus("FILLED");

        when(orderRepo.findById(1L)).thenReturn(Optional.of(order));

        assertThrows(RuntimeException.class, () -> orderService.fillOrder(1L));
    }
    
    @Test
    void testPlaceOrder_SellFail() {

        OrderRequest req = new OrderRequest();
        req.setTraderId("T1");
        req.setStock("AAPL");
        req.setSector("TECH");
        req.setQuantity(100);
        req.setSide("SELL");

        when(orderRepo.countByTraderIdAndStatus("T1", "PENDING")).thenReturn(0L);
        when(portfolioRepo.findByTraderIdAndStock("T1", "AAPL"))
                .thenReturn(Optional.of(new Portfolio("T1","AAPL","TECH",10)));

        assertThrows(RuntimeException.class, () -> orderService.placeOrder(req));
    }
    
    @Test
    void testFillOrder_NotFound() {

        when(orderRepo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> orderService.fillOrder(1L));
    }
    
    @Test
    void testCancelOrder_NotPending() {

        Order order = new Order();
        order.setStatus("FILLED");

        when(orderRepo.findById(1L)).thenReturn(Optional.of(order));

        assertThrows(RuntimeException.class, () -> orderService.cancelOrder(1L));
    }
}