package com.innoShop.InnoShop.controller;

import com.innoShop.InnoShop.dto.PromoCodeRequestDTO;
import com.innoShop.InnoShop.dto.PromoCodeResponseDTO;
import com.innoShop.InnoShop.service.PromoCodeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promos")
@CrossOrigin("*")
public class PromoCodeController {

    private final PromoCodeService promoCodeService;

    public PromoCodeController(PromoCodeService promoCodeService) {
        this.promoCodeService = promoCodeService;
    }

    @PostMapping("/validate")
    public PromoCodeResponseDTO validatePromo(@RequestBody PromoCodeRequestDTO request) {
        return promoCodeService.validatePromo(request);
    }
}
