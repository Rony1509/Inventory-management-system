package com.sales_management.controller;

import com.sales_management.entity.Database;
import com.sales_management.entity.Employee;
import com.sales_management.util.Navigator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Controller for managing employee-related operations.
 * Handles functionalities such as adding, deleting, and displaying employees.
 */
public class EmployeeManagementController {

    // FXML Fields for user inputs and table
    @FXML private TextField nameField, phoneField, addressField;
    @FXML private TableView<Employee> employeeTable;
    @FXML private TableColumn<Employee, Integer> idColumn;
    @FXML private TableColumn<Employee, String> nameColumn;
    @FXML private TableColumn<Employee, String> phoneColumn;
    @FXML private TableColumn<Employee, String> addressColumn;

    // ObservableList to manage table data and database connection
    private final ObservableList<Employee> employeeList = FXCollections.observableArrayList();
    private final Connection conn = new Database().getConnection();

    /**
     * Initializes the controller. Configures the table columns and loads employees.
     */
    @FXML
    private void initialize() {
        // Set up table column bindings
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));

        // Bind ObservableList to the table and load data
        employeeTable.setItems(employeeList);
        loadEmployees();
    }

    /**
     * Loads employees from the database whose status is 'hired' and populates the table.
     */
    private void loadEmployees() {
        employeeList.clear();
        String query = "SELECT * FROM employees WHERE status='hired'";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                employeeList.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Handles the addition of a new employee.
     * Validates the input fields and updates the database.
     */
    @FXML
    private void handleAddEmployee() {
        String name = nameField.getText();
        String phone = phoneField.getText();
        String address = addressField.getText();

        if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "All fields are required").show();
            return;
        }

        String query = "INSERT INTO employees (name, phone, address, status) VALUES (?, ?, ?, 'hired')";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, address);
            ps.executeUpdate();
            loadEmployees(); // Refresh table data
        } catch (SQLException e) {
            e.printStackTrace();
        }
        clearInputFields();
    }

    /**
     * Handles the deletion of an employee.
     * Updates the employee's status to 'removed'.
     */
    @FXML
    private void handleDeleteEmployee() {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "No employee selected").show();
            return;
        }

        String query = "UPDATE employees SET status='removed' WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, selected.getId());
            ps.executeUpdate();
            loadEmployees(); // Refresh table data
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Clears the text fields for adding or updating employees.
     */
    private void clearInputFields() {
        nameField.clear();
        phoneField.clear();
        addressField.clear();
    }

    /**
     * Handles navigation back to the previous scene.
     */
    @FXML
    private void goBack() {
        Navigator.pop(); // Navigate back to the previous view (e.g., Owner Dashboard)
    }
}