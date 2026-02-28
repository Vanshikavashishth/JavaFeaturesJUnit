package org.example.service;

import org.example.model.Order;

import java.util.List;
import java.util.stream.Collectors;

public class OrderService {

    public double getTotalPrice(List<Order> orders){
        return orders.stream().mapToDouble(Order::getPrice).sum();
    }

    public List<Order> getOrdersAboveThreshold(List<Order> orders, double threshold){
        return orders.stream().filter(order->order.getPrice() > threshold).collect(Collectors.toList());
    }
}
