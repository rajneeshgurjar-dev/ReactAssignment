package com.innoShop.InnoShop.service;

import com.innoShop.InnoShop.entity.Product;
import java.util.List;

public interface ProductService {
    List<String> getCategories();
    List<Product> getAll();
    Product getById(Long id);
    List<Product> getByCategory(String category);
}
