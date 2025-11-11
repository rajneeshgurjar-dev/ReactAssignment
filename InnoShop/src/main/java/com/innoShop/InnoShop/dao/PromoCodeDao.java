package com.innoShop.InnoShop.dao;

import com.innoShop.InnoShop.entity.PromoCode;
import java.util.Optional;

public interface PromoCodeDao {
    Optional<PromoCode> findByCode(String code);
}