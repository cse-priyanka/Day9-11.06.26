package com.example.CoffeeOrder;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffee")
public class CoffeeController {
    private final CoffeeService service;
    public CoffeeController(CoffeeService service){

        this.service=service;
    }
    @PostMapping
    public Model ordercoffee(@RequestBody Model request){
        return service.orderCoffee(request.getCustomerName() ,request.getType());
    }
    @GetMapping
    public List<Model> getOrders(){

        return service.getOrders();
    }



}