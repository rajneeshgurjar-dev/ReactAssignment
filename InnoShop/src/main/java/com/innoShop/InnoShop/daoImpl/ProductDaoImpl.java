package com.innoShop.InnoShop.daoImpl;

import com.innoShop.InnoShop.dao.ProductDao;
import com.innoShop.InnoShop.entity.Product;
import com.innoShop.InnoShop.repository.ProductRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductDaoImpl implements ProductDao {

    private final ProductRepository productRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<String> getAllCategories() {
        return entityManager.createQuery(
                "SELECT DISTINCT p.category FROM Product p", String.class
        ).getResultList();
    }


    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public List<Product> findByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }
}
