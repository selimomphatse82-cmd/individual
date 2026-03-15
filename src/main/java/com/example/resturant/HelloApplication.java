package com.example.resturant;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        this.primaryStage = stage;

        // Load login scene first
        showLoginScene();
    }

    private void showLoginScene() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/resturant/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        primaryStage.setTitle("Login / Register - The Grand Restaurant");
        primaryStage.setScene(scene);

        // Pass reference of primaryStage to controller so it can switch scene
        LoginController controller = fxmlLoader.getController();
        controller.setMainApp(this);

        primaryStage.show();
    }

    // Method to switch to main restaurant interface
    public void showRestaurantScene() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/resturant/restaurant.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 700);
        primaryStage.setTitle("The Grand Restaurant");
        primaryStage.setScene(scene);
    }

    public static void main(String[] args) {
        launch();
    }
}