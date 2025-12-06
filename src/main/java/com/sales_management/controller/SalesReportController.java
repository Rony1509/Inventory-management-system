//package com.sales_management.controller;
//
//
//
//
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//
//public class SalesReportController {
//
//    @FXML
//    private TableView<SaleItem> salesTable;
//
//    @FXML
//    private TableColumn<SaleItem, String> productColumn;
//
//    @FXML
//    private TableColumn<SaleItem, Double> priceColumn;
//
//    @FXML
//    private TableColumn<SaleItem, Integer> quantityColumn;
//
//    @FXML
//    private TableColumn<SaleItem, Double> totalColumn;
//
//    @FXML
//    private Label grandTotalLabel;
//
//    private final ObservableList<SaleItem> salesData = FXCollections.observableArrayList();
//
//    @FXML
//    public void initialize() {
//        productColumn.setCellValueFactory(new PropertyValueFactory<>("product"));
//        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
//        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
//        totalColumn.setCellValueFactory(new PropertyValueFactory<>("total"));
//
//        // Sample data (you can replace it with real DB data)
//        salesData.addAll(
//                new SaleItem("Product A", 10.0, 2),
//                new SaleItem("Product B", 15.5, 1),
//                new SaleItem("Product C", 5.75, 4)
//        );
//
//        salesTable.setItems(salesData);
//        updateGrandTotal();
//    }
//
//    private void updateGrandTotal() {
//        double total = 0;
//        for (SaleItem item : salesData) {
//            total += item.getTotal();
//        }
//        grandTotalLabel.setText(String.format("$%.2f", total));
//    }
//
//    public static class SaleItem {
//        private final String product;
//        private final double price;
//        private final int quantity;
//
//        public SaleItem(String product, double price, int quantity) {
//            this.product = product;
//            this.price = price;
//            this.quantity = quantity;
//        }
//
//        public String getProduct() {
//            return product;
//        }
//
//        public double getPrice() {
//            return price;
//        }
//
//        public int getQuantity() {
//            return quantity;
//        }
//
//        public double getTotal() {
//            return price * quantity;
//        }
//    }
//}
//


// SalesReportController.java - Updated with real database data
package com.sales_management.controller;

import com.sales_management.entity.Database;
import com.sales_management.util.Navigator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SalesReportController {

    @FXML private TableView<SaleItem> salesTable;
    @FXML private TableColumn<SaleItem, String> productColumn;
    @FXML private TableColumn<SaleItem, Double> priceColumn;
    @FXML private TableColumn<SaleItem, Integer> quantityColumn;
    @FXML private TableColumn<SaleItem, Double> totalColumn;
    @FXML private Label grandTotalLabel;

    private Database database;
    private final ObservableList<SaleItem> salesData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        database = new Database();

        productColumn.setCellValueFactory(new PropertyValueFactory<>("product"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        totalColumn.setCellValueFactory(new PropertyValueFactory<>("total"));

        loadSalesData();
        salesTable.setItems(salesData);
        updateGrandTotal();
    }

    private void loadSalesData() {
        salesData.clear();
        try (PreparedStatement ps = database.getConnection().prepareStatement(
                "SELECT p.name, oi.price, oi.quantity " +
                        "FROM order_items oi " +
                        "JOIN products p ON oi.product_id = p.id " +
                        "ORDER BY oi.id DESC")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String productName = rs.getString("name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");

                salesData.add(new SaleItem(productName, price, quantity));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateGrandTotal() {
        double total = salesData.stream()
                .mapToDouble(SaleItem::getTotal)
                .sum();
        grandTotalLabel.setText(String.format("$%.2f", total));
    }

    public void refreshData() {
        loadSalesData();
        updateGrandTotal();
    }
    @FXML
    private void goBack() {
        Navigator.pop();
    }

    public static class SaleItem {
        private final String product;
        private final double price;
        private final int quantity;

        public SaleItem(String product, double price, int quantity) {
            this.product = product;
            this.price = price;
            this.quantity = quantity;
        }

        public String getProduct() { return product; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
        public double getTotal() { return price * quantity; }
    }

}
