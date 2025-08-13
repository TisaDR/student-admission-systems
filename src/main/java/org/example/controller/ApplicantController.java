package org.example.controller;

import dao.ApplicantDAO;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.Applicant;

import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ApplicantController {

    @FXML private TextField usernameField;
    @FXML private TextField fullNameField;
    @FXML private PasswordField passwordField;
    @FXML private Label statusLabel;

    private File photoFile;
    private final ApplicantDAO applicantDAO = new ApplicantDAO();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @FXML
    private void handlePhotoUpload() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Photo");
        photoFile = fileChooser.showOpenDialog(new Stage());
        if (photoFile != null) {
            statusLabel.setText("Photo selected: " + photoFile.getName());
        }
    }

    @FXML
    private void handleSignup() {
        String username = usernameField.getText();
        String fullName = fullNameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || fullName.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please fill all fields!");
            return;
        }

        // Run DB operations in a separate thread
        executor.submit(() -> {
            if (applicantDAO.isDuplicate(username, fullName)) {
                Platform.runLater(() -> statusLabel.setText("Username or Full Name already exists!"));
                return;
            }

            Applicant applicant = new Applicant();
            applicant.setUsername(username);
            applicant.setFull_name(fullName);
            applicant.setPassword(password);
            applicant.setPhotoPath(photoFile != null ? photoFile.getAbsolutePath() : null);

            applicantDAO.saveApplicant(applicant);

            Platform.runLater(() -> {
                statusLabel.setText("Signup successful!");
                clearFields();
            });
        });
    }

    private void clearFields() {
        usernameField.clear();
        fullNameField.clear();
        passwordField.clear();
        photoFile = null;
    }
}
