//package com.sales_management.util;
//
//
//
//public class Session {
//    private static Session instance;
//    private String username;
//    private String role;
//
//    private Session() {}
//
//    public static Session getInstance() {
//        if (instance == null) {
//            instance = new Session();
//        }
//        return instance;
//    }
//
//    public void login(String username, String role) {
//        this.username = username;
//        this.role = role;
//    }
//
//    public void logout() {
//        this.username = null;
//        this.role = null;
//    }
//
//    public String getUsername() {
//        return username;
//    }
//
//    public String getRole() {
//        return role;
//    }
//
//    public boolean isLoggedIn() {
//        return username != null && role != null;
//    }
//
//    public boolean isOwner() {
//        return "owner".equalsIgnoreCase(role);
//    }
//
//    public boolean isEmployee() {
//        return "employee".equalsIgnoreCase(role);
//    }
//}

// src/com/sales_management/Session.java

