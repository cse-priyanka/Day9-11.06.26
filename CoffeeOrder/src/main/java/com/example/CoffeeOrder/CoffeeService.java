package com.example.CoffeeOrder;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class CoffeeService {
    private List<Model> orders = new ArrayList<>();
    private AtomicInteger counter = new AtomicInteger(1);//auto id generator

    //Business logic:add a cofee order
    public Model orderCoffee(String customerName,String type){
        Model order=new Model();
        order.setId(counter.getAndIncrement());//auto id
        order.setCustomerName(customerName);
        order.setType(type);
        orders.add(order);
        return order;

    }
    public List<Model>  getOrders(){
        return orders;
    }

}