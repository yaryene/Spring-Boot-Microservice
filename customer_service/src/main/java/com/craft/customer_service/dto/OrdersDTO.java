package com.craft.customer_service.dto;

import lombok.Data;

@Data
public class OrdersDTO {
    private String id;
    private String customerId;
    private String product;
    private Double amount;
}
