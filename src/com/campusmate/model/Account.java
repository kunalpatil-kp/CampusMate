package com.campusmate.model;

/**
 * Backward-compatibility wrapper extending com.campusmate.accounts.Account.
 */
public class Account extends com.campusmate.accounts.Account {

    public Account() {
        super();
    }

    public Account(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }
}
