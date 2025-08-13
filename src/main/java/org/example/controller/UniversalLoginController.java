package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.example.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.mindrot.jbcrypt.BCrypt;

public class UniversalLoginController {

    @FXML private ComboBox<String> roleComboBox;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Hyperlink registerLink;
    @FXML private Label statusLabel;

    @FXML
    private void initialize() {
        loginButton.setOnAction(e -> handleLogin());
        registerLink.setOnAction(e -> openRegistrationPage());
    }

    private void openRegistrationPage() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/view/ApplicantRegistration.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) registerLink.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String role = roleComboBox.getValue();

        if (username.isEmpty() || password.isEmpty() || role == null) {
            statusLabel.setText("Please fill all fields.");
            return;
        }

        String entity = switch (role) {
            case "Administrator" -> "Administrator";
            case "Registrar"     -> "Registrar";
            case "Applicant"     -> "Applicant";
            default -> null;
        };
        if (entity == null) {
            statusLabel.setText("Invalid role selected.");
            return;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // fetch password hash as String
            var query = session.createQuery(
                    "select u.password from " + entity + " u where u.username = :username",
                    String.class
            );
            query.setParameter("username", username);
            String hash = query.uniqueResult();

            if (hash == null) {
                statusLabel.setText("User not found.");
                return;
            }
            hash = hash.trim();

            // Guard against invalid hashes to avoid crash
            if (!(hash.startsWith("$2a$") || hash.startsWith("$2b$")) || hash.length() < 50) {
                statusLabel.setText("Account password is not a valid hash. Please reset seed data.");
                System.err.println("Invalid bcrypt hash for user " + username + ": '" + hash + "'");
                return;
            }

            if (org.mindrot.jbcrypt.BCrypt.checkpw(password, hash)) {
                statusLabel.setText("Login successful!");
                // TODO: route to dashboards here
            } else {
                statusLabel.setText("Incorrect password.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Login failed. See logs.");
        }
    }


}
