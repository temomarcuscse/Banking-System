/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bankingsystem.controller;

import com.mycompany.bankingsystem.BankData;
import com.mycompany.bankingsystem.Customer;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private void handleLogin() {

        String customerID = usernameField.getText().trim();
        String password = passwordField.getText();

        if (customerID.isEmpty() || password.isEmpty()) {
            showAlert("Missing Information",
                    "Please enter your customer ID and password.");
            return;
        }

        Customer customer = BankData.bank.findCustomerByID(customerID);

        if (customer == null) {
            showAlert("Login Failed",
                    "Customer ID not found. Please register first.");
            return;
        }

        // Temporary demonstration login.
        // Real password authentication will be added with the database.
        if (!password.equals("1234")) {
            showAlert("Login Failed", "Incorrect password.");
            return;
        }

       BankData.currentCustomer = customer;

        try {
            FXMLLoader loader = new FXMLLoader(
            getClass().getResource(
                "/com/mycompany/bankingsystem/boundary/AccountView.fxml"
            )
            );

            Parent root = loader.load();

            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
            stage.setTitle("Banking System - My Accounts");

            } catch (Exception e) {
            showAlert("Navigation Error",
            "Could not open the account screen: " + e.getMessage());
            }
        }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
