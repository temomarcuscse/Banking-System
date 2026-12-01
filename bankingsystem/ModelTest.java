/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.bankingsystem;

public class ModelTest {

    public static void main(String[] args) {

        // Create a bank customer
        Customer customer = new Customer(
                "CUSTTEST",
                "Thabang",
                "Morwe",
                "T&T Logistics",
                "Gaborone",
                "71234567",
                "tmorwe@gmail.com"
        );

        // Create a cheque account with BWP 1000
        ChequeAccount cheque = new ChequeAccount(
                "ACC001",
                1000.00,
                "Main Branch",
                customer
        );

        // Register the account under the customer
        customer.openAccount(cheque);

        System.out.println("Initial Balance: BWP "
                + cheque.getBalance());

        // Test deposit
        cheque.deposit(200.00);

        System.out.println("After Deposit: BWP "
                + cheque.getBalance());

        // Test withdrawal
        cheque.withdraw(400.00);

        System.out.println("After Withdrawal: BWP "
                + cheque.getBalance());

        // Display transaction history
        System.out.println("\nTRANSACTION HISTORY:");

        for (Transaction transaction : cheque.getTransactions()) {
            System.out.println(transaction);
        }
    }
}

