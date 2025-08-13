package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class UniversalLoginController {

    @FXML
    private ComboBox<String> roleComboBox;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Hyperlink registerLink;

    @FXML
    public void initialize() {
        roleComboBox.getItems().addAll("Applicant", "Registrar", "Administrator");

        // Show register link only for applicants
        roleComboBox.setOnAction(event -> {
            String selectedRole = roleComboBox.getValue();
            registerLink.setVisible("Applicant".equals(selectedRole));
        });

        loginButton.setOnAction(event -> handleLogin());
        registerLink.setOnAction(event -> openRegistration());
    }

    private void handleLogin() {
        String role = roleComboBox.getValue();
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (role == null || username.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Error", "All fields are required!");
            return;
        }

        // TODO: Replace with real DB logic
        if ("Applicant".equals(role) && username.equals("applicant") && password.equals("123")) {
            showAlert(Alert.AlertType.INFORMATION, "Login Successful", "Welcome Applicant!");
        } else if ("Registrar".equals(role) && username.equals("registrar") && password.equals("123")) {
            showAlert(Alert.AlertType.INFORMATION, "Login Successful", "Welcome Registrar!");
        } else if ("Administrator".equals(role) && username.equals("admin") && password.equals("123")) {
            showAlert(Alert.AlertType.INFORMATION, "Login Successful", "Welcome Administrator!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid credentials!");
        }
    }

    private void openRegistration() {
        showAlert(Alert.AlertType.INFORMATION, "Registration", "Opening Applicant Registration Page...");
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.show();
    }
}
