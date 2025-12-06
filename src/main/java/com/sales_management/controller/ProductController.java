////package com.sales_management.controller;
////
////
////
////// ProductController.java
////
////
////import javafx.fxml.FXML;
////import javafx.scene.control.*;
////
////public class ProductController {
////    @FXML private TextField nameField, descriptionField, priceField, stockField;
////    @FXML private TableView<?> productTable;
////
////    @FXML
////    private void handleAddProduct() {
////        // Logic to add product to database
////    }
////}
////
////package com.sales_management.controller;
////
////import com.sales_management.entity.Database;
////import com.sales_management.entity.Product;
////import javafx.collections.FXCollections;
////import javafx.collections.ObservableList;
////import javafx.fxml.FXML;
////import javafx.scene.control.*;
////
////import java.sql.Connection;
////import java.sql.PreparedStatement;
////import java.sql.ResultSet;
////import java.sql.SQLException;
////
////public class ProductController {
////
////    @FXML private TextField nameField, descriptionField, priceField, stockField;
////    @FXML private TableView<Product> productTable;
////    @FXML private TableColumn<Product, Integer> idColumn;
////    @FXML private TableColumn<Product, String> nameColumn;
////    @FXML private TableColumn<Product, String> descColumn;
////    @FXML private TableColumn<Product, Double> priceColumn;
////    @FXML private TableColumn<Product, Integer> stockColumn;
////
////    private ObservableList<Product> productList = FXCollections.observableArrayList();
////
////    private final Connection conn = new Database().getConnection();
////
////    @FXML
////    public void initialize() {
////        // Bind table columns
////        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()).asObject());
////        nameColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
////        descColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDescription()));
////        priceColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleDoubleProperty(cellData.getValue().getPrice()).asObject());
////        stockColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getStock()).asObject());
////
////        loadProducts();
////    }
////
////    private void loadProducts() {
////        productList.clear();
////        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM products");
////             ResultSet rs = ps.executeQuery()) {
////            while (rs.next()) {
////                productList.add(new Product(
////                        rs.getInt("id"),
////                        rs.getString("name"),
////                        rs.getString("description"),
////                        rs.getDouble("price"),
////                        rs.getInt("stock")
////                ));
////            }
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////        productTable.setItems(productList);
////    }
////
////    @FXML
////    private void handleAddProduct() {
////        String name = nameField.getText();
////        String desc = descriptionField.getText();
////        double price = Double.parseDouble(priceField.getText());
////        int stock = Integer.parseInt(stockField.getText());
////
////        try (PreparedStatement ps = conn.prepareStatement(
////                "INSERT INTO products (name, description, price, stock) VALUES (?, ?, ?, ?)")) {
////            ps.setString(1, name);
////            ps.setString(2, desc);
////            ps.setDouble(3, price);
////            ps.setInt(4, stock);
////            ps.executeUpdate();
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////
////        // Refresh the table
////        loadProducts();
////
////        // Clear form
////        nameField.clear();
////        descriptionField.clear();
////        priceField.clear();
////        stockField.clear();
////    }
////}
//
//package com.sales_management.controller;
//
//import com.sales_management.Session;
//import com.sales_management.entity.Database;
//import com.sales_management.entity.Product;
//import com.sales_management.util.Navigator;
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.fxml.FXML;
//import javafx.scene.control.*;
//import javafx.scene.layout.VBox;
//
//import java.sql.*;
//
//public class ProductController {
//
//
//    @FXML private TextField nameField, descriptionField, priceField, stockField;
//    @FXML private TableView<Product> productTable;
//    @FXML private TableColumn<Product, Integer> idColumn;
//    @FXML private TableColumn<Product, String>  nameColumn;
//    @FXML private TableColumn<Product, String>  descColumn;
//    @FXML private TableColumn<Product, Double> priceColumn;
//    @FXML private TableColumn<Product, Integer> stockColumn;
//    @FXML private VBox formBox;           // ইনপুট‑ব্লকের parent
//
//    /* ---------- স্টেট ---------- */
//    private final ObservableList<Product> productList = FXCollections.observableArrayList();
//    private final Connection conn = new Database().getConnection();
//    private boolean isOwner;              // বর্তমান ইউজারের role
//
//    /* ---------- initialize ---------- */
//    @FXML
//    public void initialize() {
//
//        /* 1) role বের করি */
//        isOwner = "owner".equalsIgnoreCase(Session.getRole());
//
//        /* 2) Table‑column বাইন্ডিং */
//        idColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getId()).asObject());
//        nameColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getName()));
//        descColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getDescription()));
//        priceColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleDoubleProperty(c.getValue().getPrice()).asObject());
//        stockColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getStock()).asObject());
//
//        /* 3) ডেটা লোড ও UI কনফিগ */
//        loadProducts();
//        productTable.setEditable(false);   // শুধু দেখার জন্য
//        applyRole();                       // Owner না হলে ফর্ম লুকাই
//    }
//
//    /* ---------- role‑ভিত্তিক UI কনফিগ ---------- */
//    private void applyRole() {
//        if (!isOwner && formBox != null) {
//            formBox.setManaged(false);   // layout থেকে সরিয়ে দেয়
//            formBox.setVisible(false);   // UI‑এ দেখায় না
//        }
//    }
//
//    /* ---------- ডেটাবেস থেকে প্রডাক্ট লোড ---------- */
//    private void loadProducts() {
//        productList.clear();
//        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM products");
//             ResultSet rs = ps.executeQuery()) {
//
//            while (rs.next()) {
//                productList.add(new Product(
//                        rs.getInt("id"),
//                        rs.getString("name"),
//                        rs.getString("description"),
//                        rs.getDouble("price"),
//                        rs.getInt("stock")
//                ));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        productTable.setItems(productList);
//    }
//
//    /* ---------- Add Product (Owner only) ---------- */
//    @FXML
//    private void handleAddProduct() {
//        if (!isOwner) return;   // employee হলে কিছুই করবে না
//
//        String name  = nameField.getText();
//        String desc  = descriptionField.getText();
//        double price = Double.parseDouble(priceField.getText());
//        int    stock = Integer.parseInt(stockField.getText());
//
//        try (PreparedStatement ps =
//                     conn.prepareStatement("INSERT INTO products (name, description, price, stock) VALUES (?, ?, ?, ?)")) {
//            ps.setString(1, name);
//            ps.setString(2, desc);
//            ps.setDouble(3, price);
//            ps.setInt(4, stock);
//            ps.executeUpdate();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//
//        loadProducts();        // টেবিল রিফ্রেশ
//        nameField.clear(); descriptionField.clear(); priceField.clear(); stockField.clear();
//    }
//    @FXML
//    private void goBack() {
//        Navigator.pop();    // আগের Scene = Owner Dashboard
//    }
//
//
//}

package com.sales_management.controller;

import com.sales_management.Session;
import com.sales_management.entity.Database;
import com.sales_management.entity.Product;
import com.sales_management.util.Navigator;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.*;

public class ProductController {

    @FXML private TextField nameField, descriptionField, priceField, stockField;
    @FXML private TableView<Product> productTable;
    @FXML private TableColumn<Product, Number> serialColumn; // 🔢 serial no
    @FXML private TableColumn<Product, Integer> idColumn;
    @FXML private TableColumn<Product, String> nameColumn;
    @FXML private TableColumn<Product, String> descColumn;
    @FXML private TableColumn<Product, Double> priceColumn;
    @FXML private TableColumn<Product, Integer> stockColumn;
    @FXML private VBox formBox;

    private final ObservableList<Product> productList = FXCollections.observableArrayList();
    private final Connection conn = new Database().getConnection();
    private boolean isOwner;

    @FXML
    public void initialize() {
        isOwner = "owner".equalsIgnoreCase(Session.getRole());

        serialColumn.setCellValueFactory(col ->
                new ReadOnlyObjectWrapper<>(productTable.getItems().indexOf(col.getValue()) + 1));

        idColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getId()).asObject());
        nameColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getName()));
        descColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getDescription()));
        priceColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleDoubleProperty(c.getValue().getPrice()).asObject());
        stockColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getStock()).asObject());

        loadProducts();
        productTable.setEditable(false);
        applyRole();
    }

    private void applyRole() {
        if (!isOwner && formBox != null) {
            formBox.setManaged(false);
            formBox.setVisible(false);
        }
    }

    private void loadProducts() {
        productList.clear();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM products");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                productList.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        productTable.setItems(productList);
    }

    @FXML
    private void handleAddProduct() {
        if (!isOwner) return;

        String name = nameField.getText();
        String desc = descriptionField.getText();
        double price;
        int stock;

        try {
            price = Double.parseDouble(priceField.getText());
            stock = Integer.parseInt(stockField.getText());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Price and Stock must be numeric.");
            return;
        }

        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO products (name, description, price, stock) VALUES (?, ?, ?, ?)")) {
            ps.setString(1, name);
            ps.setString(2, desc);
            ps.setDouble(3, price);
            ps.setInt(4, stock);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        loadProducts();
        clearForm();
    }

    @FXML
    private void handleDeleteProduct() {
        if (!isOwner) return;

        Product selected = productTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a product to delete.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete?", ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        confirm.setTitle("Confirm Delete");

        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try (PreparedStatement ps = conn.prepareStatement("DELETE FROM products WHERE id = ?")) {
                    ps.setInt(1, selected.getId());
                    int affected = ps.executeUpdate();
                    if (affected > 0) {
                        productList.remove(selected);
                        loadProducts();
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Error", "Delete failed.");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                    showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
                }
            }
        });
    }

    @FXML
    private void goBack() {
        Navigator.pop();
    }

    private void clearForm() {
        nameField.clear();
        descriptionField.clear();
        priceField.clear();
        stockField.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
