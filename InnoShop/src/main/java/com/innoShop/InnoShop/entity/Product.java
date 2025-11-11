package com.innoShop.InnoShop.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // ✅ Required Primary Key

    @Column(nullable = false)
    private String title;

    private double price;

    @Column(length = 2000)
    private String description;

    private String category;

    @Column(length = 1000)
    private String image;

    private double ratingRate;
    private int ratingCount;

    public Product(String title, double price, String description, String category, String image, double ratingRate, int ratingCount) {
        this.title = title;
        this.price = price;
        this.description = description;
        this.category = category;
        this.image = image;
        this.ratingRate = ratingRate;
        this.ratingCount = ratingCount;
    }
}

