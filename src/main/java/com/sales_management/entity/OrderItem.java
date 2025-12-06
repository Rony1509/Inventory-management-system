package com.sales_management.entity;

/**
 * Represents an item in an order.
 * Includes details about the product, quantity, and pricing.
 */
public class OrderItem {

    // Fields
    private int id;
    private int orderId;
    private int productId;
    private String productName;
    private int quantity;
    private double price;

    // Default Constructor
    public OrderItem() {
        // No-args constructor for frameworks/libraries
    }

    /**
     * Constructs an OrderItem with the given details.
     *
     * @param productId   the ID of the product
     * @param productName the name of the product
     * @param quantity    the quantity of the product in the order
     * @param price       the price of the product
     */
    public OrderItem(int productId, String productName, int quantity, double price) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Calculates the total cost for this order item.
     *
     * @return the total cost (price * quantity)
     */
    public double getTotal() {
        return price * quantity;
    }
}