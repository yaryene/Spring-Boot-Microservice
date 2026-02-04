package com.craft.customer_service.service;


import com.craft.customer_service.model.Customer;
import com.craft.customer_service.repo.CustomerRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepo customerRepo;

    public CustomerService(CustomerRepo repo){
        this.customerRepo = repo;
    }

    // CRUD -- CREATE -- addCustomer

    public Customer saveCustomer(Customer customer){
        return customerRepo.save(customer);
    }

    // READ -- GET
    public List<Customer> getAllCustomers(){
        return customerRepo.findAll();
    }
    // READ
    public Optional<Customer> getCustomerById(String id){
        return customerRepo.findById(id);
    }

    // DELETE
    public void deleteCustomer(String id){
        customerRepo.deleteById(id);
    }

}
