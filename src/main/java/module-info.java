module com.sales_management {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    // opens com.sales_managementmanagement.controller to javafx.fxml, javafx.base;
    opens com.sales_management.entity to javafx.base;
    exports com.sales_management.controller;
    exports com.sales_management;
    opens com.sales_management.controller to javafx.fxml;
    // <-- THIS FIXES THE FXML INJECTION ERROR
    opens com.sales_management to javafx.fxml;
}