package com.innoShop.InnoShop.controller;

import com.innoShop.InnoShop.dto.CheckoutRequestDTO;
import com.innoShop.InnoShop.entity.Order;
import com.innoShop.InnoShop.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // ✅ Checkout - Create Order with address + items + promo
    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(@RequestBody CheckoutRequestDTO request) {
        return ResponseEntity.ok(orderService.checkout(request));
    }

    // ✅ Get Order by ID
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        System.out.println("order controller");
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    // ✅ Get All Orders
    @GetMapping
    public ResponseEntity<?> getAllOrders() {
        return ResponseEntity.ok(orderService.getOrders());
    }
}
