/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bankingsystem.controller;

import com.mycompany.bankingsystem.Account;
import com.mycompany.bankingsystem.BankData;
import com.mycompany.bankingsystem.Customer;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class AccountController {

    @FXML
    private Label customerNameLabel;

    @FXML
    private Label customerIDLabel;

    @FXML
    private TableView<Account> accountsTable;

    @FXML
    private TableColumn<Account, String> accountNumberColumn;

    @FXML
    private TableColumn<Account, String> accountTypeColumn;

    @FXML
    private TableColumn<Account, String> branchColumn;

    @FXML
    private TableColumn<Account, Number> balanceColumn;

    @FXML
    public void initialize() {

        accountNumberColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getAccountNumber()));

        accountTypeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getClass().getSimpleName()));

        branchColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getBranch()));

        balanceColumn.setCellValueFactory(data ->
                new SimpleDoubleProperty(
                        data.getValue().getBalance()));

        Customer customer = BankData.currentCustomer;

        if (customer == null) {
            customerNameLabel.setText("No customer logged in");
            customerIDLabel.setText("-");
            accountsTable.setItems(
                    FXCollections.observableArrayList());
            return;
        }

        customerNameLabel.setText(
                customer.getFirstName() + " "
                + customer.getLastName());

        customerIDLabel.setText(customer.getCustomerID());

        accountsTable.setItems(
                FXCollections.observableArrayList(
                        customer.getAccounts()));
    }
}