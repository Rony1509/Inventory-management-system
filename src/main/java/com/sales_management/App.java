package com.sales_management;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

import com.sales_management.util.Navigator; // Import the Navigator class

public class App extends Application {

    private static Stage stage;

    @Override
    public void start(Stage primaryStage) {
        try {
            // Load the initial FXML file
            URL url = getClass().getResource("/com/sales_management/login.fxml");
            System.out.println("FXML URL: " + url);
            
            if (url == null) {
                throw new RuntimeException("FXML file not found.");
            }
            
            Parent root = FXMLLoader.load(url);
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
            stage = primaryStage; // Set the primary stage
            
            Navigator.setStage(primaryStage); // Register stage to the Navigator class
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void load(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(App.class.getResource(fxmlPath));
            stage.setScene(new Scene(root)); // Change the scene with the provided FXML file
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Handle the exception
        }
    }

    public static void main(String[] args) {
        launch(args); // Launch the JavaFX application
    }
}