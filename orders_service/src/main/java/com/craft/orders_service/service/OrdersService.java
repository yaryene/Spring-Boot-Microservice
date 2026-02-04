package com.craft.orders_service.service;


import com.craft.orders_service.model.Orders;
import com.craft.orders_service.repo.OrdersRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrdersService {
    private final OrdersRepo ordersRepo;

    public OrdersService(OrdersRepo repo){
        this.ordersRepo = repo;
    }

    public Orders saveOrders(Orders order){
        return ordersRepo.save(order);
    }

    public List<Orders> getOrdersByCustomerID(String customerId){
        return ordersRepo.findByCustomerId(customerId);
    }

    public List<Orders> getAllOrders() {
        return ordersRepo.findAll();
    }
    public Optional<Orders> getOrdersById(String id){
        return ordersRepo.findById(id);
    }
    public void deleteOrders(String id){
        ordersRepo.deleteById(id);
    }


}
