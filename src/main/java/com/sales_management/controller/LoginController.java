package com.sales_management.controller;

// LoginController.java


import com.sales_management.App;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import com.sales_management.entity.Database;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

//    @FXML
//    private void handleLogin() {
//        String username = usernameField.getText();
//        String password = passwordField.getText();
//        Database db = new Database();
//        String role = db.authenticateUser(username, password);
//        if (role == null) {
//            errorLabel.setText("Invalid credentials!");
//        } else if (role.equals("owner")) {
//            App.load("/com/sales_management/rony_dash.fxml");
//        } else {
//            App.load("/com/sales_management/employee_dash.fxml");
//        }
//    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        Database db = new Database();
        String role = db.authenticateUser(username, password);

        if (role == null) {
            errorLabel.setText("Invalid credentials!");
            return;
        }

        // 🔥 একবার রোল সেভ করলাম
        com.sales_management.Session.setRole(role);

        if (role.equals("owner")) {
            App.load("/com/sales_management/rony_dash.fxml");
        } else {
            App.load("/com/sales_management/employee_dash.fxml");
        }
    }

}