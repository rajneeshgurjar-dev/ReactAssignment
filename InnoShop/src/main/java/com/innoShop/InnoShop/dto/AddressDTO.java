package com.innoShop.InnoShop.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AddressDTO {
    private String fullName;
    private String phone;
    private String street;
    private String city;
    private String pincode;
}