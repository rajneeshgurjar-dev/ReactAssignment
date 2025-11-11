package com.innoShop.InnoShop.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PromoCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    private double discountPercent; // e.g., 10 means 10% off

    private LocalDate expiryDate;


    public PromoCode(String code, double discountPercent, LocalDate expiryDate) {
        this.code = code;
        this.discountPercent = discountPercent;
        this.expiryDate = expiryDate;
    }

}
