package com.exelynt.ecommerce.controller;

import com.exelynt.ecommerce.entity.Order;
import com.exelynt.ecommerce.entity.PaymentStatus;
import com.exelynt.ecommerce.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private OrderRepository orderRepository;

    @PostMapping("/pay")
    public Order pay(@RequestParam Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setPaymentStatus(PaymentStatus.SUCCESS);

        return orderRepository.save(order);
    }
}