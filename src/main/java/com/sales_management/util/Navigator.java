package com.sales_management.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Navigator is a utility class for handling scene navigation in a JavaFX application.
 * It manages the application's main stage and maintains a history stack for scene navigation.
 */
public final class Navigator {

    // Fields
    private static Stage mainStage;                // Single main stage for the application
    private static final Deque<Scene> history = new ArrayDeque<>();  // Stack to track scene history

    // Private constructor to prevent instance creation
    private Navigator() { }

    /**
     * Registers the primary stage of the application during startup.
     *
     * @param stage the primary stage to be set as the main stage
     */
    public static void setStage(Stage stage) {
        mainStage = stage;
    }

    /**
     * Navigates to a new scene specified by the FXML path.
     * Pushes the current scene to the history stack.
     *
     * @param fxmlPath the path of the FXML file to be loaded
     * @throws IOException if the FXML file cannot be loaded
     */
    public static void push(String fxmlPath) throws IOException {
        if (mainStage.getScene() != null) {
            history.push(mainStage.getScene());    // Save current scene to stack
        }
        mainStage.setScene(loadScene(fxmlPath));
    }

    /**
     * Navigates back to the previous scene available in the history stack.
     * Does nothing if the history stack is empty.
     */
    public static void pop() {
        if (!history.isEmpty()) {
            mainStage.setScene(history.pop());    // Load the last scene from stack
        }
    }

    /**
     * Clears the scene history stack.
     */
    public static void clear() {
        history.clear();                          // Clear the history stack
    }

    /**
     * Loads a new scene from the specified FXML file.
     *
     * @param fxml the relative path of the FXML file to be loaded
     * @return the loaded scene
     * @throws IOException if the FXML file cannot be loaded
     */
    private static Scene loadScene(String fxml) throws IOException {
        return new Scene(FXMLLoader.load(Navigator.class.getResource(fxml)));
    }
}