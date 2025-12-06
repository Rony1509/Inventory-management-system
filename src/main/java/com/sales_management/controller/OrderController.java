package com.sales_management.controller;

import com.sales_management.Session;
import com.sales_management.entity.Database;
import com.sales_management.entity.Order;
import com.sales_management.entity.OrderItem;
import com.sales_management.util.Navigator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OrderController {

    /* ---------- FXML ---------- */
    @FXML private TableView<Order> orderTable;
    @FXML private TableColumn<Order, Integer> orderIdColumn;
    @FXML private TableColumn<Order, Integer> customerIdColumn;
    @FXML private TableColumn<Order, String> orderDateColumn;
    @FXML private TableColumn<Order, Double> totalAmountColumn;

    @FXML private ComboBox<String> customerCombo;
    @FXML private ComboBox<String> productCombo;
    @FXML private TextField quantityField;
    @FXML private ListView<OrderItem> orderItemsList;
    @FXML private Label totalLabel;
    @FXML private Button addItemButton;
    @FXML private Button createOrderButton;
    @FXML private Button deleteOrderButton;
    @FXML private VBox formBox;

    /* ---------- State ---------- */
    private final Database database = new Database();
    private final ObservableList<Order> orders            = FXCollections.observableArrayList();
    private final ObservableList<OrderItem> currentItems  = FXCollections.observableArrayList();
    private boolean isOwner;

    private static final DateTimeFormatter DB_FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /* ---------- Init ---------- */
    @FXML
    public void initialize() {

        isOwner = "owner".equalsIgnoreCase(Session.getRole());

        orderIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        orderDateColumn.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
        totalAmountColumn.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));

        orderItemsList.setItems(currentItems);
        loadOrders();

        if (isOwner) {
            loadCustomers();
            loadProducts();

            addItemButton.setOnAction(e -> addItemToOrder());
            createOrderButton.setOnAction(e -> handleCreateSale());
            deleteOrderButton.setOnAction(e -> handleDeleteOrder());
        }

        applyRole();
    }

    private void applyRole() {
        if (!isOwner && formBox != null) {
            formBox.setManaged(false);
            formBox.setVisible(false);
        }
    }

    /* ---------- Load Helpers ---------- */
    private void loadOrders() {
        orders.clear();
        String sql = """
            SELECT id, customer_id, order_date,
                   (SELECT SUM(quantity*price) FROM order_items WHERE order_id = orders.id) AS total
            FROM orders ORDER BY order_date DESC""";

        try (PreparedStatement ps = database.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Order o = new Order();
                o.setId(rs.getInt("id"));
                o.setCustomerId(rs.getInt("customer_id"));
                o.setOrderDate(LocalDateTime.parse(rs.getString("order_date"), DB_FMT));
                o.setTotalAmount(rs.getDouble("total"));
                orders.add(o);
            }
        } catch (SQLException e) { e.printStackTrace(); }

        orderTable.setItems(orders);
    }

    private void loadCustomers() {
        customerCombo.getItems().clear();
        try (PreparedStatement ps = database.getConnection()
                .prepareStatement("SELECT id, name FROM customers");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                customerCombo.getItems().add(rs.getInt("id") + " - " + rs.getString("name"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private void loadProducts() {
        productCombo.getItems().clear();
        try (PreparedStatement ps = database.getConnection()
                .prepareStatement("SELECT id, name, price FROM products WHERE stock > 0");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                productCombo.getItems().add(
                        rs.getInt("id") + " - " + rs.getString("name")
                                + " ($" + rs.getDouble("price") + ")");
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    /* ---------- Add Item ---------- */
    private void addItemToOrder() {
        if (!checkOwner()) return;

        if (productCombo.getValue() == null || quantityField.getText().isEmpty()) {
            showAlert("Please select a product and enter quantity"); return;
        }

        try {
            int productId = Integer.parseInt(productCombo.getValue().split(" - ")[0]);
            int qty       = Integer.parseInt(quantityField.getText());

            try (PreparedStatement ps = database.getConnection()
                    .prepareStatement("SELECT name, price FROM products WHERE id = ?")) {
                ps.setInt(1, productId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    currentItems.add(new OrderItem(
                            productId, rs.getString("name"), qty, rs.getDouble("price")));
                    updateTotal(); quantityField.clear();
                }
            }
        } catch (NumberFormatException nfe) {
            showAlert("Quantity must be a number");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private void updateTotal() {
        double total = currentItems.stream().mapToDouble(OrderItem::getTotal).sum();
        totalLabel.setText(String.format("Total: $%.2f", total));
    }

    /* ---------- Create Sale ---------- */
    private void handleCreateSale() {
        if (!checkOwner()) return;

        if (customerCombo.getValue() == null)          { showAlert("Select a customer"); return; }
        if (currentItems.isEmpty())                    { showAlert("Add items to order"); return; }

        try {
            int customerId = Integer.parseInt(customerCombo.getValue().split(" - ")[0]);
            int orderId    = createOrder(customerId);

            for (OrderItem it : currentItems) {
                addOrderItem(orderId, it);
                updateProductStock(it.getProductId(), -it.getQuantity()); // stock কম
            }

            currentItems.clear();
            customerCombo.setValue(null);
            productCombo.setValue(null);
            totalLabel.setText("Total: $0.00");

            loadOrders();
            showAlert("Order created successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error creating order: " + e.getMessage());
        }
    }

    /* DB helpers for create */
    private int createOrder(int custId) throws SQLException {
        String sql = "INSERT INTO orders (customer_id, order_date) VALUES (?, ?)";
        try (PreparedStatement ps = database.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, custId);
            ps.setString(2, LocalDateTime.now().format(DB_FMT));
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        }
        throw new SQLException("Failed to create order");
    }

    private void addOrderItem(int orderId, OrderItem it) throws SQLException {
        try (PreparedStatement ps = database.getConnection().prepareStatement(
                "INSERT INTO order_items (order_id, product_id, quantity, price) VALUES (?,?,?,?)")) {
            ps.setInt(1, orderId);
            ps.setInt(2, it.getProductId());
            ps.setInt(3, it.getQuantity());
            ps.setDouble(4, it.getPrice());
            ps.executeUpdate();
        }
    }

    private void updateProductStock(int productId, int adjust) throws SQLException {
        try (PreparedStatement ps = database.getConnection()
                .prepareStatement("UPDATE products SET stock = stock + ? WHERE id = ?")) {
            ps.setInt(1, adjust);
            ps.setInt(2, productId);
            ps.executeUpdate();
        }
    }

    /* ---------- Delete Order ---------- */
    @FXML
    private void handleDeleteOrder() {
        if (!checkOwner()) return;

        Order sel = orderTable.getSelectionModel().getSelectedItem();
        if (sel == null) { showAlert("Please select an order to delete"); return; }

        Alert c = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete Order #" + sel.getId() + " ?", ButtonType.OK, ButtonType.CANCEL);
        c.setHeaderText(null);
        if (c.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) return;

        Connection conn = database.getConnection();
        try {
            conn.setAutoCommit(false);

            /* stock ফেরত */
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT product_id, quantity FROM order_items WHERE order_id=?")) {
                ps.setInt(1, sel.getId());
                ResultSet rs = ps.executeQuery();
                while (rs.next()) updateProductStock(rs.getInt("product_id"), rs.getInt("quantity"));
            }

            /* order_items + orders delete */
            try (PreparedStatement ps = conn.prepareStatement("DELETE FROM order_items WHERE order_id=?")) {
                ps.setInt(1, sel.getId()); ps.executeUpdate();
            }
            try (PreparedStatement ps = conn.prepareStatement("DELETE FROM orders WHERE id=?")) {
                ps.setInt(1, sel.getId()); ps.executeUpdate();
            }

            conn.commit();
            loadOrders();
            showAlert("Order deleted successfully!");

        } catch (SQLException ex) {
            try { conn.rollback(); } catch (SQLException ignored) {}
            ex.printStackTrace();
            showAlert("Delete failed: " + ex.getMessage());
        } finally {
            try { conn.setAutoCommit(true); } catch (SQLException ignored) {}
        }
    }

    /* ---------- Misc ---------- */
    private boolean checkOwner() { return isOwner; }

    private void showAlert(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null); a.setTitle("Info"); a.showAndWait();
    }

    @FXML private void goBack() { Navigator.pop(); }
}
