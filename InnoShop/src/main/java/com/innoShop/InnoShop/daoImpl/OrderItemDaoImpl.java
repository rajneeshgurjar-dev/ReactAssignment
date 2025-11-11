package com.innoShop.InnoShop.daoImpl;

import com.innoShop.InnoShop.dao.OrderItemDao;
import com.innoShop.InnoShop.entity.OrderItem;
import com.innoShop.InnoShop.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class OrderItemDaoImpl implements OrderItemDao {

    @Autowired
    private OrderItemRepository orderItemRepository;


    @Override
    public OrderItem save(OrderItem item) {
        return orderItemRepository.save(item);
    }
}
