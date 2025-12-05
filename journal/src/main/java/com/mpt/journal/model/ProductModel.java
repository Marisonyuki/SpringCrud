package com.mpt.journal.model;

public class ProductModel {
    private int Id;
    private String name;
    private String description;
    private String category;
    private double price;
    public ProductModel(int id, String Name, String Description, String Category, double Price) {
        Id = id;
        name = Name;
        description = Description;
        category = Category;
        price = Price;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}