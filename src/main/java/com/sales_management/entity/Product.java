package com.sales_management.entity;

/**
 * Represents a Product in the sales_management.
 * Includes details such as name, description, price, and stock availability.
 */
public class Product {

    // Fields
    private int id;
    private String name;
    private String description;
    private double price;
    private int stock;

    /**
     * Constructs a Product with the given details.
     *
     * @param id          the unique identifier of the product
     * @param name        the name of the product
     * @param description the description of the product
     * @param price       the price of the product
     * @param stock       the available stock of the product
     */
    public Product(int id, String name, String description, double price, int stock) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    // Getters
    public int getId() {
        return id;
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

    public int getStock() {
        return stock;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}