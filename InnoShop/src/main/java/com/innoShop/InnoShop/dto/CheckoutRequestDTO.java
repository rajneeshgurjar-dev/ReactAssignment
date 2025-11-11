package com.innoShop.InnoShop.dto;

import lombok.*;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CheckoutRequestDTO {

    private List<CartItemDTO> items;
    private String promoCode;

    private AddressDTO address; // ✅ nested DTO for address
}