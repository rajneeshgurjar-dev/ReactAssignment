package com.innoShop.InnoShop.service;

import com.innoShop.InnoShop.dto.CheckoutRequestDTO;
import com.innoShop.InnoShop.entity.Order;

import java.util.List;

public interface OrderService {
    Order placeOrder(Order order);
    Order getOrderById(Long id);
    List<Order> getOrders();
    Order checkout(CheckoutRequestDTO request);
}

