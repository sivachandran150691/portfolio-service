package com.fnxt.trading.service;

import com.fnxt.trading.entity.Order;
import com.fnxt.trading.entity.Portfolio;
import com.fnxt.trading.repository.PortfolioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PortfolioServiceTest {

    @Mock
    private PortfolioRepository repo;

    @InjectMocks
    private PortfolioService service;

    @Test
    void testAddStock_NewStock() {

       
        when(repo.findByTraderIdAndStock("T1", "AAPL"))
                .thenReturn(Optional.empty());

        Order order = new Order();
        order.setTraderId("T1");
        order.setStock("AAPL");
        order.setSector("TECH");
        order.setQuantity(10);

        service.addStock(order);

        verify(repo).save(any(Portfolio.class)); 
    }
    
    @Test
    void testReduceStock_Delete() {

        Portfolio p = new Portfolio("T1","AAPL","TECH",10);

        when(repo.findByTraderIdAndStock("T1","AAPL"))
                .thenReturn(Optional.of(p));

        Order order = new Order();
        order.setTraderId("T1");
        order.setStock("AAPL");
        order.setQuantity(10); // FULL SELL

        service.reduceStock(order);

        verify(repo).delete(p); //
    }
    
    @Test
    void testReduceStock_Update() {

        Portfolio p = new Portfolio("T1","AAPL","TECH",20);

        when(repo.findByTraderIdAndStock("T1","AAPL"))
                .thenReturn(Optional.of(p));

        Order order = new Order();
        order.setTraderId("T1");
        order.setStock("AAPL");
        order.setQuantity(10);

        service.reduceStock(order);

        verify(repo).save(p);
    }
    
    @Test
    void testAddStock_Existing() {

        Portfolio existing = new Portfolio("T1","AAPL","TECH",10);

        when(repo.findByTraderIdAndStock("T1","AAPL"))
                .thenReturn(Optional.of(existing));

        Order order = new Order();
        order.setTraderId("T1");
        order.setStock("AAPL");
        order.setSector("TECH");
        order.setQuantity(5);

        service.addStock(order);

        verify(repo).save(existing);
    }
    
    @Test
    void testGetPortfolioResponse() {

        List<Portfolio> list = List.of(
                new Portfolio("T1","AAPL","TECH",100),
                new Portfolio("T1","TSLA","TECH",50)
        );

        when(repo.findByTraderId("T1")).thenReturn(list);

        var result = service.getPortfolioResponse("T1");

        assertEquals(2, result.getPositions().size());
        assertEquals(150, result.getSectorBreakdown().get("TECH"));
    }
}