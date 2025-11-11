package com.innoShop.InnoShop.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private String title;
    private double price;
    private int qty;
    private String image;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
}