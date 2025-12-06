package com.sales_management.controller;

import com.sales_management.Session;
import com.sales_management.entity.Customer;
import com.sales_management.entity.Database;
import com.sales_management.util.Navigator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Controller class for managing customer-related functionality.
 * Handles customer data operations and UI interactions.
 */
public class CustomerController {

    // FXML Fields
    @FXML private TextField nameField, phoneField, emailField;
    @FXML private TableView<Customer> customerTable;
    @FXML private TableColumn<Customer, Integer> idColumn;
    @FXML private TableColumn<Customer, String> nameColumn;
    @FXML private TableColumn<Customer, String> phoneColumn;
    @FXML private TableColumn<Customer, String> emailColumn;
    @FXML private VBox formBox;

    // Internal Attributes
    private final Connection conn = new Database().getConnection();
    private final ObservableList<Customer> customerList = FXCollections.observableArrayList();
    private boolean isOwner;

    /**
     * Initialize method called during UI load. 
     * Sets configurations for the TableView and checks session role for permissions.
     */
    @FXML
    public void initialize() {
        isOwner = "owner".equalsIgnoreCase(Session.getRole());

        idColumn.setCellValueFactory(d -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getId()).asObject());
        nameColumn.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getName()));
        phoneColumn.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getPhone()));
        emailColumn.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getEmail()));

        loadCustomers();  // Load customer data from the database
        customerTable.setEditable(false);  // Disable editing
        applyRole();     // Adjust UI components based on user role
    }

    /**
     * Applies role-based UI control. Restricts access to form controls for non-owners.
     */
    private void applyRole() {
        if (!isOwner && formBox != null) {
            formBox.setManaged(false);
            formBox.setVisible(false);
        }
    }

    /**
     * Loads customer data from the database and updates the TableView.
     */
    private void loadCustomers() {
        customerList.clear();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM customers");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                customerList.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        customerTable.setItems(customerList);
    }

    /**
     * Handles the addition of a new customer. Validates inputs and updates the database.
     */
    @FXML
    private void handleAddCustomer() {
        if (!isOwner) return;

        String name = nameField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();

        if (name.isEmpty() || phone.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Name and Phone are required").show();
            return;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement("INSERT INTO customers (name, phone, email) VALUES (?, ?, ?)")) {
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        loadCustomers();  // Reload customer data
        nameField.clear();
        phoneField.clear();
        emailField.clear();
    }

    /**
     * Navigates back to the previous scene.
     */
    @FXML
    private void goBack() {
        Navigator.pop();
    }
}