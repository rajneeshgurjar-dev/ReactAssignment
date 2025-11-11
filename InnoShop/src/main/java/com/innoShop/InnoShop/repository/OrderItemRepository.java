package com.innoShop.InnoShop.repository;

import com.innoShop.InnoShop.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}