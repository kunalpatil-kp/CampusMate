package com.campusmate.accounts;

/**
 * Experiment 7: User-Defined Packages (Package: com.campusmate.accounts)
 * 
 * Demonstrates:
 * - Financial/wallet domain encapsulation in 'com.campusmate.accounts'
 * - State and behavioral methods (deposit, withdraw)
 */
public class Account {
    private String accountNumber;
    private String holderName;
    private double balance;

    public Account() {
        this.accountNumber = "ACC-0000";
        this.holderName = "Unknown Holder";
        this.balance = 0.0;
    }

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = Math.max(0.0, balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.printf("Successfully deposited ₹%.2f into account %s. Current Balance: ₹%.2f%n",
                    amount, accountNumber, balance);
        } else {
            System.out.println("Deposit failed: Deposit amount must be positive.");
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal failed: Amount must be positive.");
            return false;
        }

        if (amount <= balance) {
            this.balance -= amount;
            System.out.printf("Successfully withdrew ₹%.2f from account %s. Remaining Balance: ₹%.2f%n",
                    amount, accountNumber, balance);
            return true;
        } else {
            System.out.printf("Withdrawal failed: Insufficient funds in account %s. Balance: ₹%.2f, Requested: ₹%.2f%n",
                    accountNumber, balance, amount);
            return false;
        }
    }

    public void displayAccountInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Package        : com.campusmate.accounts");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.printf("Current Balance: ₹%.2f%n", balance);
        System.out.println("----------------------------------------");
    }

    @Override
    public String toString() {
        return String.format("Account[No=%s, Holder=%s, Balance=₹%.2f]", accountNumber, holderName, balance);
    }
}
