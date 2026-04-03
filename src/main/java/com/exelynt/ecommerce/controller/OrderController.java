package com.exelynt.ecommerce.controller;

import com.exelynt.ecommerce.entity.Order;
import com.exelynt.ecommerce.entity.PaymentStatus;
import com.exelynt.ecommerce.repository.OrderRepository;
import com.exelynt.ecommerce.service.OrderService;
import com.exelynt.ecommerce.dto.OrderResponse;
import com.exelynt.ecommerce.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    // ✅ PLACE ORDER
    @PostMapping("/place")
    public Order placeOrder(
            @RequestParam Long userId,
            @RequestParam String address) {

        return orderService.createOrder(userId, address);
    }

    // ✅ GET ALL ORDERS
    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // ✅ PAYMENT 
    @PutMapping("/pay/{id}")
    public Order payOrder(@PathVariable Long id) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setPaymentStatus(PaymentStatus.SUCCESS);
        return orderRepository.save(order);
    }
    
    @GetMapping("/user/{userId}")
    public List<OrderResponse> getOrdersByUser(@PathVariable Long userId) {

        List<Order> orders = orderRepository.findByUserId(userId);

        return orders.stream().map(order -> new OrderResponse(
                order.getId(),

                // USER INFO
                order.getUser().getName(),
                order.getUser().getEmail(),

                // PRODUCTS → NAMES
                order.getProducts()
                        .stream()
                        .map(Product::getName)
                        .toList(),

                // ORDER DETAILS
                order.getTotalPrice(),
                order.getShippingAddress(),

                // ENUM → STRING
                order.getPaymentStatus().name()
        )).toList();
    }
}