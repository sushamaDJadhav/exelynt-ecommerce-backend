package com.exelynt.ecommerce.controller;

import com.exelynt.ecommerce.entity.Cart;
import com.exelynt.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    //  ADD TO CART
    @PostMapping("/add")
    public Cart addToCart(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam int quantity) {

        return cartService.addToCart(userId, productId, quantity);
    }

    //  GET USER CART
    @GetMapping("/{userId}")
    public List<Cart> getCart(@PathVariable Long userId) {
        return cartService.getUserCart(userId);
    }
    
 // REMOVE ITEM FROM CART
    @DeleteMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id) {
        cartService.removeFromCart(id);
        return "Item removed";
    }

    // UPDATE QUANTITY
    @PutMapping("/update")
    public Cart updateCart(
            @RequestParam Long cartId,
            @RequestParam int quantity) {

        return cartService.updateCart(cartId, quantity);
    }
}