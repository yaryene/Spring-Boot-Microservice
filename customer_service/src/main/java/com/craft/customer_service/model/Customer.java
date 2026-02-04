package com.craft.customer_service.model;


import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "customer")
@Data
public class Customer {
    @Id
    private String id;

    private String name;
    private String email;
}
