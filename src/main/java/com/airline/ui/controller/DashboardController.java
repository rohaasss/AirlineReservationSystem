package com.airline.ui.controller;

import com.airline.App;
import com.airline.auth.AuthService;
import com.airline.auth.SessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class DashboardController {

    @FXML private BorderPane rootPane;
    @FXML private Label      welcomeLabel;
    @FXML private Label      roleLabel;
    @FXML private VBox       adminOnlySection;

    private final AuthService authService = new AuthService();

    @FXML
    public void initialize() {
        welcomeLabel.setText("Welcome, " + SessionManager.getCurrentUsername() + "!");
        roleLabel.setText("Role: " + SessionManager.getCurrentUser().getRole());

        // Hide admin-only section for regular users
        if (!SessionManager.isAdmin()) {
            adminOnlySection.setVisible(false);
            adminOnlySection.setManaged(false);
        }

        // Show flights panel by default
        showFlights();
    }

    @FXML
    public void showFlights() {
        loadPanel("/com/airline/ui/fxml/flights.fxml");
    }

    @FXML
    public void showPassengers() {
        loadPanel("/com/airline/ui/fxml/passengers.fxml");
    }

    @FXML
    public void showBookings() {
        loadPanel("/com/airline/ui/fxml/bookings.fxml");
    }

    @FXML
    public void handleLogout() {
        authService.logout();
        try {
            App.showLoginScreen();
            App.getPrimaryStage().setResizable(false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadPanel(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            rootPane.setCenter(loader.load());
        } catch (IOException e) {
            System.err.println("Failed to load panel: " + fxmlPath + " — " + e.getMessage());
        }
    }
}
