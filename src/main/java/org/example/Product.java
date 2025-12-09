package org.example;

import java.time.LocalDateTime;

public class Product {

    private int id;
    private String name;
    private LocalDateTime creationDateTime;
    private double price;
    private Category category;


    public Product(int id, LocalDateTime creationDateTime, String name, Double price,Category category) {
        this.id = id;
        this.creationDateTime = creationDateTime;
        this.name = name;
        this.price = price;
        this.category = category;
    }
    public String getName() {
        return name;
    }

    public String getCategoryName(){
        return getName();
    }

    @Override
    public String toString() {
        return "id : " + id + " creation date time : " + creationDateTime + " name : " +
                name + " price  : " + price +" categories : " + category;
    }
}
