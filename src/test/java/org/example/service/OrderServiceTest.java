package org.example.service;

import org.example.model.Order;
import org.junit.jupiter.api.Test;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

    private final OrderService service = new OrderService();

    @Test
    void testTotalPrice(){
        List<Order> orders = List.of(
                new Order(1, 100),
                new Order(2, 300)
        );

        assertEquals(400, service.getTotalPrice(orders));
    }

    @Test
    void testFilterAboveThreshold(){

        List<Order> orders = List.of(
                new Order(1, 100),
                new Order(2, 300)
        );

        List<Order> result = service.getOrdersAboveThreshold(orders, 200);

        assertEquals(1, result.size());
    }
}
