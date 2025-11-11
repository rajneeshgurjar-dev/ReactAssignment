package com.innoShop.InnoShop.repository;

import com.innoShop.InnoShop.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
