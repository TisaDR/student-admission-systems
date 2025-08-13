package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.Administrator;

public class AdminDashboardController {

    @FXML private Label welcomeLabel;

    public void setUser(Administrator admin) {
        if (admin != null) {
            welcomeLabel.setText("Welcome, " + admin.getFull_name() + "!");
        }
    }
}
