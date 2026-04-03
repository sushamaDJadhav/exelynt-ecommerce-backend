package com.exelynt.ecommerce.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartResponse {

    private Long id;
    private int quantity;

    private String productName;
    private double price;

    private String userName;
}