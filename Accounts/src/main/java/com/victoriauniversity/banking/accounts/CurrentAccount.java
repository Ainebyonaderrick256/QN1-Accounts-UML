package com.victoriauniversity.banking.accounts;

public class CurrentAccount extends Account {
    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        // May take balance negative but only as far as the overdraft limit
        if (amount > 0 && (this.balance - amount) >= -this.overdraft) {
            this.balance -= amount;
            return true;
        }
        return false;
    }
}