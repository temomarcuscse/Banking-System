/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bankingsystem.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import com.mycompany.bankingsystem.BankData;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RegistrationController {

    @FXML
    private TextField customerIDField;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField employerNameField;

    @FXML
    private TextField employerAddressField;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private TextField emailField;
    
  

@FXML
private void handleRegister() {
    String customerID = customerIDField.getText().trim();
    String firstName = firstNameField.getText().trim();
    String lastName = lastNameField.getText().trim();
    String employerName = employerNameField.getText().trim();
    String employerAddress = employerAddressField.getText().trim();
    String phoneNumber = phoneNumberField.getText().trim();
    String email = emailField.getText().trim();

    if (customerID.isEmpty() || firstName.isEmpty()
            || lastName.isEmpty() || phoneNumber.isEmpty()
            || email.isEmpty()) {
        showAlert("Missing Information",
                "Please complete all required fields.");
        return;
    }

    try {
        BankData.bank.registerCustomer(customerID, firstName, lastName,
                employerName, employerAddress, phoneNumber, email);

        showAlert("Success",
                "Customer registered successfully!");

        clearFields();

    } catch (IllegalArgumentException e) {
        showAlert("Registration Error", e.getMessage());
    }
}

private void showAlert(String title, String message) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
}

private void clearFields() {
    customerIDField.clear();
    firstNameField.clear();
    lastNameField.clear();
    employerNameField.clear();
    employerAddressField.clear();
    phoneNumberField.clear();
    emailField.clear();
   
}

@FXML
private void goToLogin() {
    try {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                    "/com/mycompany/bankingsystem/boundary/LoginView.fxml"
                )
        );

        Parent root = loader.load();

        Stage stage = (Stage) customerIDField.getScene().getWindow();

        stage.setScene(new Scene(root, 800, 600));
        stage.setTitle("Banking System - Login");

    } catch (Exception e) {
        showAlert("Navigation Error",
                "Could not open login screen: " + e.getMessage());
    }
}

}
