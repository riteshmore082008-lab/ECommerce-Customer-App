package com.example.recycleview_assignment;

public class Product {

    private int image;
    private String name;
    private String description;
    private double price;

    public Product(int image, String name, String description, double price){
        this.image = image;
        this.name = name;
        this.description = description;
        this.price = price;

    }

    public int getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }
}
