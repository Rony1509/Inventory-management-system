package com.sales_management.controller;

import com.sales_management.App;
import com.sales_management.Session;
import com.sales_management.util.Navigator;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

public class OwnerDashboardController {

    @FXML private Button productButton;
    @FXML private Button customerButton;
    @FXML private Button orderButton;
    @FXML private Button salesReportButton;
    @FXML private Button employeeButton;

    @FXML
    private void openProductView() throws IOException {
        Navigator.push("/com/sales_management/product.fxml");
    }

    @FXML
    private void openCustomerView() throws IOException {
        Navigator.push("/com/sales_management/customer.fxml");
    }

    @FXML
    private void openOrderView() throws IOException {
        Navigator.push("/com/sales_management/order.fxml");
    }

    @FXML
    private void openSalesReport() throws IOException {
        Navigator.push("/com/sales_management/sales_report.fxml");
    }

    @FXML
    private void openEmployeeManagement() throws IOException {
        Navigator.push("/com/sales_management/emp_manage.fxml");
    }

    @FXML
    private void handleLogout() {
        Session.clear();               // Clear role/session
        App.load("/com/sales_management/login.fxml");  // Load login page
        Navigator.clear();             // Clear navigation history
    }
}
