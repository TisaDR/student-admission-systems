package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.Applicant;
import org.example.ApplicantDAO;

public class ApplicantRegistrationController {

    @FXML private TextField fullNameField;
    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Button registerButton;
    @FXML private Label statusLabel;

    @FXML
    private void initialize() {
        registerButton.setOnAction(e -> handleRegistration());
    }

    private void handleRegistration() {
        String fullName = fullNameField.getText();
        String username = usernameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (fullName.isEmpty() || username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            statusLabel.setText("All fields are required.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            statusLabel.setText("Passwords do not match.");
            return;
        }

        if (ApplicantDAO.isDuplicate(username, fullName)) {
            statusLabel.setText("Username or full name already exists.");
            return;
        }

        Applicant applicant = new Applicant();
        applicant.setFull_name(fullName);
        applicant.setUsername(username);
        applicant.setEmail(email);
        applicant.setPassword(password);

        boolean success = ApplicantDAO.save(applicant);
        if (success) {
            statusLabel.setText("Registration successful!");
            clearFields();
        } else {
            statusLabel.setText("Registration failed. Check logs.");
        }
    }

    private void clearFields() {
        fullNameField.clear();
        usernameField.clear();
        emailField.clear();
        passwordField.clear();
        confirmPasswordField.clear();
    }
}
