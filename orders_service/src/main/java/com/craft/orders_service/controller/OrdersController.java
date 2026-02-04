package com.craft.orders_service.controller;

import com.craft.orders_service.model.Orders;
import com.craft.orders_service.service.OrdersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders") // baseurl
public class OrdersController {
    private final OrdersService ordersService;

    public OrdersController(OrdersService service){
        this.ordersService = service;
    }

    @PostMapping
    public Orders createOrders(@RequestBody Orders orders){
        return ordersService.saveOrders(orders);
    }

    @GetMapping("/customer/{custId}")
    public List<Orders> getOrdersByCustomerId(@PathVariable String custId){
        return ordersService.getOrdersByCustomerID(custId);
    }

    @GetMapping("/allorders")
    public List<Orders> getAllOrders(){
        return ordersService.getAllOrders();
    }
    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable String id){
        ordersService.deleteOrders(id);
    }
    @PutMapping("/{id}")
    public Orders updateOrder(@PathVariable String id, @RequestBody Orders newOrder){
        newOrder.setId(id);
        return ordersService.saveOrders(newOrder);
    }

}
