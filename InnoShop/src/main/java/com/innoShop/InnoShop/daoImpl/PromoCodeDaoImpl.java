package com.innoShop.InnoShop.daoImpl;

import com.innoShop.InnoShop.dao.PromoCodeDao;
import com.innoShop.InnoShop.entity.PromoCode;
import com.innoShop.InnoShop.repository.PromoCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PromoCodeDaoImpl implements PromoCodeDao {
    @Autowired
    private PromoCodeRepository promoRepo;

    @Override
    public Optional<PromoCode> findByCode(String code) {
        return promoRepo.findByCode(code);
    }
}
