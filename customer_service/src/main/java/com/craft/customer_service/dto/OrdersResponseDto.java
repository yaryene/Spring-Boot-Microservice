package com.craft.customer_service.dto;

import lombok.Data;

@Data
public class OrdersResponseDto {
    private String id;
    private String product;
    private Double amount;
}
