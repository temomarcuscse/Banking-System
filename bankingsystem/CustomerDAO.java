/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.bankingsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class CustomerDAO {

    public boolean registerCustomer(Customer customer) {

        String sql = "INSERT INTO Customers "
                + "(CustomerID, FirstName, LastName, EmployerName, "
                + "EmployerAddress, PhoneNumber, Email) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, customer.getCustomerID());
            statement.setString(2, customer.getFirstName());
            statement.setString(3, customer.getLastName());
            statement.setString(4, customer.getEmployerName());
            statement.setString(5, customer.getEmployerAddress());
            statement.setString(6, customer.getPhoneNumber());
            statement.setString(7, customer.getEmail());

            statement.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.out.println("Customer registration failed:");
            e.printStackTrace();
            return false;
        }
    }
    
    
public Customer findCustomerByID(String customerID) {

    String sql = "SELECT CustomerID, FirstName, LastName, "
            + "EmployerName, EmployerAddress, PhoneNumber, Email "
            + "FROM Customers WHERE CustomerID = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, customerID);

        try (ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                return new Customer(
                        result.getString("CustomerID"),
                        result.getString("FirstName"),
                        result.getString("LastName"),
                        result.getString("EmployerName"),
                        result.getString("EmployerAddress"),
                        result.getString("PhoneNumber"),
                        result.getString("Email")
                );
            }
        }

    } catch (SQLException e) {
        System.out.println("Customer lookup failed:");
        e.printStackTrace();
    }

    return null;
    }
}
