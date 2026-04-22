package com.airline;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        primaryStage.setTitle("Airline Ticket Reservation System");
        primaryStage.setResizable(false);
        showLoginScreen();
        primaryStage.show();
    }

    public static void showLoginScreen() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/com/airline/ui/fxml/login.fxml")
        );
        Scene scene = new Scene(loader.load(), 440, 580);
        scene.getStylesheets().add(
                App.class.getResource("/com/airline/ui/css/styles.css").toExternalForm()
        );
        primaryStage.setResizable(true);
        primaryStage.setScene(scene);
    }

    public static void showDashboard() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/com/airline/ui/fxml/dashboard.fxml")
        );
        Scene scene = new Scene(loader.load(), 1000, 660);
        scene.getStylesheets().add(
                App.class.getResource("/com/airline/ui/css/styles.css").toExternalForm()
        );
        primaryStage.setResizable(true);
        primaryStage.setScene(scene);
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
