package com.sales_management.entity;

/**
 * Represents an Employee in the sales_management.
 * Includes basic details like name, contact information, address, and employment status.
 */
public class Employee {

    // Fields
    private int id;
    private String name;
    private String phone;
    private String address;
    private String status;

    /**
     * Constructs an Employee with the given details.
     *
     * @param id      the employee's unique ID
     * @param name    the employee's name
     * @param phone   the employee's phone number
     * @param address the employee's address
     * @param status  the employee's status (e.g., "hired", "removed")
     */
    public Employee(int id, String name, String phone, String address, String status) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.status = status;
    }

    // Getters for TableView binding
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getStatus() {
        return status;
    }
}