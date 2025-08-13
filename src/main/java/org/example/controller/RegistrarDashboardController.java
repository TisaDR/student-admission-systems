package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.Registrar;

public class RegistrarDashboardController {

    @FXML private Label welcomeLabel;

    public void setUser(Registrar registrar) {
        if (registrar != null) {
            welcomeLabel.setText("Welcome, " + registrar.getFull_name() + "!");
        }
    }
}
