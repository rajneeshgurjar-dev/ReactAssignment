package com.innoShop.InnoShop.service;

import com.innoShop.InnoShop.dto.PromoCodeRequestDTO;
import com.innoShop.InnoShop.dto.PromoCodeResponseDTO;

public interface PromoCodeService {
    PromoCodeResponseDTO validatePromo(PromoCodeRequestDTO request);
}