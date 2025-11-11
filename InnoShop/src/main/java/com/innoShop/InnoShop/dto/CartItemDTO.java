package com.innoShop.InnoShop.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CartItemDTO {
    private Long productId;
    private int qty;
}