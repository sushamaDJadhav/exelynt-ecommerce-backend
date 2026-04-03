package com.exelynt.ecommerce.service;

import com.exelynt.ecommerce.entity.*;
import com.exelynt.ecommerce.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private OrderRepository orderRepository;

    public Order createOrder(Long userId, String address) {

        List<Cart> cartItems = cartRepository.findByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty!");
        }

        Order order = new Order();

        // user from first cart item
        order.setUser(cartItems.get(0).getUser());

        // extract products
        List<Product> products = cartItems.stream()
                .map(Cart::getProduct)
                .toList();

        order.setProducts(products);

        // calculate total
        double total = cartItems.stream()
                .mapToDouble(c -> c.getProduct().getPrice() * c.getQuantity())
                .sum();

        order.setTotalPrice(total);
        order.setShippingAddress(address);
        order.setPaymentStatus(PaymentStatus.PENDING);
        return orderRepository.save(order);
    }
}