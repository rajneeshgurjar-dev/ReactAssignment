package com.innoShop.InnoShop.serviceImpl;

import com.innoShop.InnoShop.dao.OrderDao;
import com.innoShop.InnoShop.dao.ProductDao;
import com.innoShop.InnoShop.dao.PromoCodeDao;
import com.innoShop.InnoShop.dto.CartItemDTO;
import com.innoShop.InnoShop.dto.CheckoutRequestDTO;
import com.innoShop.InnoShop.entity.*;
import com.innoShop.InnoShop.exception.ApiException;
import com.innoShop.InnoShop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private  OrderDao orderDao;
    @Autowired
    private ProductDao productDao;
    @Autowired
    private PromoCodeDao promoCodeDao;


    @Override
    public Order placeOrder(Order order) {
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.ORDERED);
        return orderDao.saveOrder(order);
    }

    @Override
    public Order getOrderById(Long id) {
        System.out.println("order service");
        Order order = orderDao.getOrderById(id);
        System.out.println(order);
        return order;
    }

    @Override
    public List<Order> getOrders() {
        return orderDao.getAllOrders();
    }

    @Override
    public Order checkout(CheckoutRequestDTO request) {

        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItemDTO itemDTO : request.getItems()) {
            Product p = productDao.findById(itemDTO.getProductId());
            if (p == null) {
                throw new ApiException("Product Not Found!");
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(p.getId());
            orderItem.setTitle(p.getTitle());
            orderItem.setPrice(p.getPrice());
            orderItem.setQty(itemDTO.getQty());
            orderItem.setImage(p.getImage());

            total += p.getPrice() * itemDTO.getQty();
            orderItems.add(orderItem);
        }

        double discountPercent = 0;
        if (request.getPromoCode() != null && !request.getPromoCode().trim().isEmpty()) {
            PromoCode promo = promoCodeDao.findByCode(request.getPromoCode()).orElse(null);

            if (promo != null && promo.getExpiryDate().isAfter(java.time.LocalDate.now())) {
                discountPercent = promo.getDiscountPercent();
            }
        }

        double discountAmount = total * (discountPercent / 100);
        double finalTotal = total - discountAmount;

        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.ORDERED);
        order.setTotal(finalTotal);
        order.setPromoCode(request.getPromoCode());
        order.setDiscountPercent(discountPercent);

        // ✅ Correct Address Mapping
        Address address = new Address();
        address.setFullName(request.getAddress().getFullName());
        address.setPhone(request.getAddress().getPhone());
        address.setStreet(request.getAddress().getStreet());
        address.setCity(request.getAddress().getCity());
        address.setPincode(request.getAddress().getPincode());
        order.setAddress(address);

        // ✅ Link Items
        for (OrderItem oi : orderItems) {
            oi.setOrder(order);
        }
        order.setItems(orderItems);

        return orderDao.saveOrder(order);
    }

}
