package com.example.CoffeeOrder;

public class CoffeeModel {
    private int id;
    private String customerName;
    private String type;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public String getType(){

        return type;
    }
    public void setType(String type){

        this.type=type;
    }

}