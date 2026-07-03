package com.victoriauniversity.banking.accounts;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private List<Account> accounts;

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account a) {
        if (a != null) {
            this.accounts.add(a);
        }
    }

    public double totalWorth() {
        double total = 0.0;
        for (Account acc : accounts) {
            total += acc.getBalance();
        }
        return total;
    }

    public String getName() {
        return name;
    }
}