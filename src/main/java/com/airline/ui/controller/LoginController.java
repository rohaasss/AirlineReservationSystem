package com.airline.ui.controller;

import com.airline.App;
import com.airline.auth.AuthService;
import com.airline.model.Admin;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class LoginController {

    @FXML private TextField     usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label         errorLabel;
    @FXML private VBox          registerBox;
    @FXML private TextField     regUsernameField;
    @FXML private PasswordField regPasswordField;
    @FXML private ComboBox<String> regRoleBox;
    @FXML private Label         registerErrorLabel;

    private final AuthService authService = new AuthService();

    @FXML
    public void initialize() {
        errorLabel.setVisible(false);
        registerBox.setVisible(false);
        registerBox.setManaged(false);
        if (regRoleBox != null) {
            regRoleBox.getItems().addAll("USER", "ADMIN");
            regRoleBox.setValue("USER");
        }
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showError(errorLabel, "Please enter username and password.");
            return;
        }

        Admin user = authService.login(username, password);
        if (user != null) {
            try {
                App.showDashboard();
            } catch (Exception e) {
                showError(errorLabel, "Failed to load dashboard.");
            }
        } else {
            showError(errorLabel, "Invalid username or password.");
            passwordField.clear();
        }
    }

    @FXML
    private void handleShowRegister() {
        boolean visible = !registerBox.isVisible();
        registerBox.setVisible(visible);
        registerBox.setManaged(visible);
    }

    @FXML
    private void handleRegister() {
        String username = regUsernameField.getText().trim();
        String password = regPasswordField.getText();
        String role     = regRoleBox.getValue();

        if (username.isEmpty() || password.length() < 4) {
            showError(registerErrorLabel, "Username required, password min 4 chars.");
            return;
        }

        boolean ok = authService.register(username, password, role);
        if (ok) {
            registerErrorLabel.setStyle("-fx-text-fill: #27ae60;");
            registerErrorLabel.setText("Registered successfully! You can now login.");
            registerErrorLabel.setVisible(true);
            regUsernameField.clear();
            regPasswordField.clear();
        } else {
            showError(registerErrorLabel, "Username already exists.");
        }
    }

    private void showError(Label label, String msg) {
        label.setText(msg);
        label.setVisible(true);
    }
}
