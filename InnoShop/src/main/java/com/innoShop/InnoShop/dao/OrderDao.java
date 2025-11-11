package com.innoShop.InnoShop.dao;

import com.innoShop.InnoShop.entity.Order;

import java.util.List;

public interface OrderDao {

    Order saveOrder(Order order);

    Order getOrderById(Long id);

    List<Order> getAllOrders();
}
