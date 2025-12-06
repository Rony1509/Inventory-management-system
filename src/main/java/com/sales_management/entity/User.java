package com.sales_management.entity;

/**
 * Represents a User in the sales_management.
 * Includes user details such as ID, username, password, and role.
 */
public class User {

    // Fields
    private int id;
    private String username;
    private String password;
    private String role;

    /**
     * Default no-args constructor.
     */
    public User() {
        // No-args constructor for frameworks or libraries.
    }

    /**
     * Constructs a User with the specified details.
     *
     * @param id       the unique identifier of the user
     * @param username the username for the user
     * @param password the password for the user
     * @param role     the role assigned to the user (e.g., admin, user)
     */
    public User(int id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }
}