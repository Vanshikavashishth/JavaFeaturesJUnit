package org.example.model;

public class Order {

    private int id;
    private double price;

    public Order(int id, double price){

        if(price < 0){
            throw new IllegalArgumentException("Invalid price");
        }

        this.id = id;
        this.price = price;
    }

    public double getPrice(){
        return price;
    }


}
