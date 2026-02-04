package com.craft.orders_service.repo;

import com.craft.orders_service.model.Orders;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrdersRepo extends MongoRepository<Orders, String> {
    // Find all orders for a specific customer
    List<Orders> findByCustomerId(String customerId);
}
