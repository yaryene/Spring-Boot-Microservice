package com.craft.customer_service.repo;


import com.craft.customer_service.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepo extends MongoRepository<Customer, String> {
//    Customer findByEmail(String email);
}
