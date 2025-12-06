package com.sales_management.entity;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Represents an Order made by a customer.
 * Contains order details such as customer, order items, and total amount.
 */
public class Order {

    // Fields
    private int id;
    private int customerId;
    private LocalDateTime orderDate;
    private List<OrderItem> items;
    private double totalAmount;

    // Default Constructor
    public Order() {
        // No-args constructor for frameworks/libraries
    }

    /**
     * Constructs an Order with the given details.
     *
     * @param customerId the ID of the customer who placed the order
     * @param orderDate  the date and time of the order
     * @param items      the list of items in the order
     */
    public Order(int customerId, LocalDateTime orderDate, List<OrderItem> items) {
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.items = items;
        calculateTotal();
    }

    /**
     * Calculates the total amount for the order based on the items and their quantity.
     */
    private void calculateTotal() {
        totalAmount = items.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
        calculateTotal(); // Recalculate total when items list changes
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}