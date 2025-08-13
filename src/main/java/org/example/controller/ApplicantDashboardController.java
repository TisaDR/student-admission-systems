package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.Applicant;

public class ApplicantDashboardController {

    @FXML private Label welcomeLabel;

    public void setUser(Applicant applicant) {
        if (applicant != null) {
            welcomeLabel.setText("Welcome, " + applicant.getFull_name() + "!");
        }
    }
}
