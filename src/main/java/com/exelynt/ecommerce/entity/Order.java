
package com.exelynt.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Many orders belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // 🔗 Many products in one order
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "order_products",
        joinColumns = @JoinColumn(name = "order_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    
    private List<Product> products;

    private Double totalPrice;

    private String shippingAddress;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;
    }