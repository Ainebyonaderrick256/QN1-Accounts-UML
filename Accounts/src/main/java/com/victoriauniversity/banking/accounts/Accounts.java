package com.victoriauniversity.banking.accounts;

public class Accounts {
    public static void main(String[] args) {
        Customer customer = new Customer("John Doe");

        SavingsAccount savings = new SavingsAccount("SA-101", 100000, 5.0);
        CurrentAccount current = new CurrentAccount("CA-202", 50000, 20000);

        customer.addAccount(savings);
        customer.addAccount(current);

        System.out.println("--- Initial System State ---");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total Customer Worth: UGX " + customer.totalWorth());

        System.out.println("\n--- Processing Transactions ---");
        // Test Savings Restriction
        boolean checkSavings = savings.withdraw(120000);
        System.out.println("Savings Withdraw 120,000 (Expected False): " + checkSavings);
        
        // Test Savings Interest
        savings.addInterest();
        System.out.println("Savings after 5% interest: " + savings.getBalance());

        // Test Current Overdraft Limit
        boolean checkCurrent = current.withdraw(65000); 
        System.out.println("Current Withdraw 65,000 (Expected True within 20k Overdraft): " + checkCurrent);
        System.out.println("New Current Balance: " + current.getBalance());

        System.out.println("\n--- Final Customer Value ---");
        System.out.println("Total Customer Worth: UGX " + customer.totalWorth());
    }
}