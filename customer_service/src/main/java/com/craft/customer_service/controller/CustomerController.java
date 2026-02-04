package com.craft.customer_service.controller;


import com.craft.customer_service.dto.OrdersDTO;
import com.craft.customer_service.dto.OrdersResponseDto;
import com.craft.customer_service.model.Customer;
import com.craft.customer_service.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    @Autowired
    RestTemplate restTemplate;

    public CustomerController(CustomerService service){
        this.customerService = service;
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer){
        return customerService.saveCustomer(customer);
    }
    @GetMapping
    public List<Customer> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Optional<Customer> getCustomerById(@PathVariable String id){
        return customerService.getCustomerById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable String id){
        customerService.deleteCustomer(id);
    }
//
//    @GetMapping("/{id}/orders")
//    public List<?> getCustomerOrdersAsList(@PathVariable Long id){
//        String url = "http://localhost:8081/api/orders/customer/" + id; // order service is called
//        List ordersByCustomer = restTemplate.getForObject(url,List.class);
//        return ordersByCustomer;
//    }

//     fetch orders for customer
    @GetMapping("/{id}/orders")
    public List<?> getCustomerOrders(@PathVariable String id){
        // call order service
        String url = "http://localhost:8081/api/orders/customer/" + id;
        List orders = restTemplate.getForObject(url, List.class);
        return orders;
    }

    @GetMapping("/{id}/orderswithdto")
    public List<OrdersResponseDto> getCustomerOrdersWithResDto(@PathVariable String id){
        String url = "http://orders-service/api/orders/customer/" + id;
        OrdersResponseDto[] customerOrders = restTemplate.getForObject(url, OrdersResponseDto[].class);
        return Arrays.asList(customerOrders);
    }

    // create an order for a customer here in customer service by calling order service
    @PostMapping("/{id}/orders")
    public OrdersDTO createCustomerOrder(@PathVariable String id, @RequestBody OrdersDTO newOrder){
        //call orders service
        String url = "http://orders-service/api/orders";
        newOrder.setCustomerId(id);
        OrdersDTO createdOrder = restTemplate.postForObject(url,newOrder, OrdersDTO.class);
        return createdOrder;
    }
}
