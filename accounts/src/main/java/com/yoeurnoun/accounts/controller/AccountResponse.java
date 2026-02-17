package com.yoeurnoun.accounts.controller;

import lombok.Getter;

@Getter
public class AccountResponse {
    // Getters and Setters:
    private Long accountId;
    private String accountNumber;
    private String accountHolderName;

    // Constructors, Getters, and Setters (omitted for brevity in this example)

    public AccountResponse(Long accountId, String accountNumber, String accountHolderName) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
}
