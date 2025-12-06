package com.sales_management.controller;

import com.sales_management.util.Navigator;
import com.sales_management.Session;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

/**
 * Controller for the Employee Dashboard.
 * Handles navigation and logout functionality for employees.
 */
public class EmployeeDashboardController {

    // FXML Buttons
    @FXML private Button productButton;
    @FXML private Button customerButton;
    @FXML private Button orderButton;
    @FXML private Button logoutButton;

    /**
     * Navigates to the Product View.
     *
     * @throws IOException if an error occurs during navigation
     */
    @FXML
    private void openProductView() throws IOException {
        Navigator.push("/com/sales_management/product.fxml");
    }

    /**
     * Navigates to the Customer View.
     *
     * @throws IOException if an error occurs during navigation
     */
    @FXML
    private void openCustomerView() throws IOException {
        Navigator.push("/com/sales_management/customer.fxml");
    }

    /**
     * Navigates to the Order View.
     *
     * @throws IOException if an error occurs during navigation
     */
    @FXML
    private void openOrderView() throws IOException {
        Navigator.push("/com/sales_management/order.fxml");
    }

    /**
     * Logs the user out by clearing the session and navigating to the login page.
     *
     * @throws IOException if an error occurs during navigation
     */
    @FXML
    private void handleLogout() throws IOException {
        Session.clear(); // Clear the session info
        Navigator.push("/com/sales_management/login.fxml"); // Navigate to login view
    }
}