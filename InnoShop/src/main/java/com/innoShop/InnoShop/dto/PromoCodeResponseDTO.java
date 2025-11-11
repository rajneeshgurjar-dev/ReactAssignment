package com.innoShop.InnoShop.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class PromoCodeResponseDTO {
    private String code;
    private double discountPercent;
    private String message;
}
