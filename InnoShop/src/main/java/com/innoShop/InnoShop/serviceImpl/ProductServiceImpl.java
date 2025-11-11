package com.innoShop.InnoShop.serviceImpl;

import com.innoShop.InnoShop.dao.ProductDao;
import com.innoShop.InnoShop.entity.Product;
import com.innoShop.InnoShop.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;

    @Override
    public List<String> getCategories() {
        return productDao.getAllCategories();
    }

    @Override
    public List<Product> getAll() {
        return productDao.findAll();
    }

    @Override
    public Product getById(Long id) {
        return productDao.findById(id);
    }

    @Override
    public List<Product> getByCategory(String category) {
        return productDao.findByCategory(category);
    }
}
