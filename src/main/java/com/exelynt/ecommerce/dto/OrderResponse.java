package com.exelynt.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponse {

    private Long id;
    private String userName;
    private String email;
    private List<String> products;
    private double totalPrice;
    private String shippingAddress;
    private String paymentStatus;
}