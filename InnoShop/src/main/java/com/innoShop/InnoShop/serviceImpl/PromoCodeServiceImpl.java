package com.innoShop.InnoShop.serviceImpl;

import com.innoShop.InnoShop.dao.PromoCodeDao;
import com.innoShop.InnoShop.dto.PromoCodeRequestDTO;
import com.innoShop.InnoShop.dto.PromoCodeResponseDTO;
import com.innoShop.InnoShop.entity.PromoCode;
import com.innoShop.InnoShop.service.PromoCodeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Slf4j
@Service
public class PromoCodeServiceImpl implements PromoCodeService {
    @Autowired
    private PromoCodeDao promoCodeDao;


    @Override
    public PromoCodeResponseDTO validatePromo(PromoCodeRequestDTO request) {
        log.info("Validating promo code: {}", request.getCode());

        PromoCode promo = promoCodeDao.findByCode(request.getCode())
                .orElse(null);

        if (promo == null) {
            return new PromoCodeResponseDTO(request.getCode(), 0, "Invalid Promo Code");
        }

        if (promo.getExpiryDate().isBefore(LocalDate.now())) {
            return new PromoCodeResponseDTO(promo.getCode(), 0, "Promo Code Expired");
        }

        return new PromoCodeResponseDTO(promo.getCode(), promo.getDiscountPercent(), "Promo Code Applied");
    }
}
