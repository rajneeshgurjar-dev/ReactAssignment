package com.innoShop.InnoShop.scheduler;   

import com.innoShop.InnoShop.dao.OrderDao;
import com.innoShop.InnoShop.entity.Order;
import com.innoShop.InnoShop.entity.OrderStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class OrderStatusScheduler {

    private final OrderDao orderDao;

    public OrderStatusScheduler(OrderDao orderDao) {
        this.orderDao = orderDao;
    }

    // Runs every 2 hours
    @Scheduled(fixedRate = 2 * 60 * 60 * 1000)
    public void updateOrderStatus() {

        List<Order> orders = orderDao.getAllOrders();

        for (Order order : orders) {

            if (order.getOrderDate() == null) continue;

            long hoursPassed = Duration.between(order.getOrderDate(), LocalDateTime.now()).toHours();

            switch (order.getStatus()) {

                case ORDERED -> {
                    if (hoursPassed >= 2) {
                        order.setStatus(OrderStatus.SHIPPED);
                        orderDao.saveOrder(order);
                    }
                }

                case SHIPPED -> {
                    if (hoursPassed >= 4) {
                        order.setStatus(OrderStatus.OUT_FOR_DELIVERY);
                        orderDao.saveOrder(order);
                    }
                }

                case OUT_FOR_DELIVERY -> {
                    if (hoursPassed >= 6) {
                        order.setStatus(OrderStatus.DELIVERED);
                        orderDao.saveOrder(order);
                    }
                }

                case DELIVERED -> {
                    // No update needed
                }
            }
        }

        System.out.println("✅ Order status scheduler executed successfully");
    }
}
