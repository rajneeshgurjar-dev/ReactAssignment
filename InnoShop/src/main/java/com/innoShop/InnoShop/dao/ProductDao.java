package com.innoShop.InnoShop.dao;

import com.innoShop.InnoShop.entity.Product;
import java.util.List;

public interface ProductDao {
    List<Product> findAll();
    Product findById(Long id);
    List<Product> findByCategory(String category);
    Product save(Product product);
    List<String> getAllCategories();
}