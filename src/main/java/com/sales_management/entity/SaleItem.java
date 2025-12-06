package com.sales_management.entity;

/**
 * Represents an item in a sale.
 * Contains details about the product, price, quantity, and the total price for the item.
 */
public class SaleItem {

    // Fields
    private final String product;
    private final double price;
    private final int quantity;

    /**
     * Constructs a SaleItem with the given product details.
     *
     * @param product  the name of the product
     * @param price    the price per unit of the product
     * @param quantity the quantity of the product in the sale
     */
    public SaleItem(String product, double price, int quantity) {
        this.product = product;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters
    public String getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    /**
     * Calculates the total cost for this sale item.
     *
     * @return the total cost (price * quantity)
     */
    public double getTotal() {
        return price * quantity;
    }
}