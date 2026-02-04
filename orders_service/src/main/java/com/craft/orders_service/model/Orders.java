package com.craft.orders_service.model;

import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "orders")
public class Orders {
    @Id
    private String id;

    private String customerId;
    private String product;
    private Double amount;
}