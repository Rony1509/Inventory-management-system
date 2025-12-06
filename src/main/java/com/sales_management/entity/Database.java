package com.sales_management.entity;

import java.sql.*;

public class Database {
    private Connection conn;

    // Constructor initializes the database connection, schema, and default users
    public Database() {
        try {
            System.out.println("Loading DB...");
            conn = DriverManager.getConnection("jdbc:sqlite:ecommerce.db");
            initializeSchema();
            seedDefaultUsers();
        } catch (SQLException e) {
            System.err.println("Error during database initialization: " + e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    // Initializes the database schema (tables)
    private void initializeSchema() throws SQLException {
        if (conn == null) {
            throw new IllegalStateException("Database connection is not established.");
        }

        String schema = """
            CREATE TABLE IF NOT EXISTS users (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT UNIQUE NOT NULL,
                password TEXT NOT NULL,
                role TEXT CHECK(role IN ('owner', 'employee')) NOT NULL
            );

            CREATE TABLE IF NOT EXISTS employees (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                phone TEXT,
                address TEXT,
                status TEXT CHECK(status IN ('hired', 'removed')) DEFAULT 'hired'
            );

            CREATE TABLE IF NOT EXISTS products (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                description TEXT,
                price REAL NOT NULL,
                stock INTEGER NOT NULL
            );

            CREATE TABLE IF NOT EXISTS customers (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                phone TEXT,
                email TEXT
            );

            CREATE TABLE IF NOT EXISTS orders (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                customer_id INTEGER,
                order_date TEXT DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (customer_id) REFERENCES customers(id)
            );

            CREATE TABLE IF NOT EXISTS order_items (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                order_id INTEGER,
                product_id INTEGER,
                quantity INTEGER,
                price REAL,
                FOREIGN KEY (order_id) REFERENCES orders(id),
                FOREIGN KEY (product_id) REFERENCES products(id)
            );
        """;

        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(schema);
        }
    }

    // Seeds default user accounts into the database
    private void seedDefaultUsers() {
        String insertUserSQL = "INSERT OR IGNORE INTO users (username, password, role) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(insertUserSQL)) {
            // Insert Owner
            ps.setString(1, "owner1");
            ps.setString(2, "pass123");
            ps.setString(3, "owner");
            ps.executeUpdate();

            // Insert Employee
            ps.setString(1, "employee1");
            ps.setString(2, "pass123");
            ps.setString(3, "employee");
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error seeding default users: " + e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    // Authenticate user credentials and get role
    public String authenticateUser(String username, String password) {
        String role = "";
        String query = "SELECT role FROM users WHERE username=? AND password=?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                role = rs.getString("role");
                System.out.println("Authenticated user: " + username + " with role: " + role);
            }
        } catch (SQLException e) {
            System.err.println("Error during authentication: " + e.getLocalizedMessage());
            e.printStackTrace();
        }

        return role;
    }

    // Getter for the database connection
    public Connection getConnection() {
        return conn;
    }
}