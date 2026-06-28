package com.teju.ecommerceapi.service;

import java.util.List;

import com.teju.ecommerceapi.entity.Order;

public interface OrderService {

    Order addOrder(Order order);

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    Order updateOrder(Long id, Order order);

    void deleteOrder(Long id);
}