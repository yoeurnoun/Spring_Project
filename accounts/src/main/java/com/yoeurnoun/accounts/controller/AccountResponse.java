package com.yoeurnoun.accounts.controller;

public class AccountResponse {
	private Long accountId;
    private String accountNumber;
    private String accountHolderName;

    // Constructors, Getters, and Setters (omitted for brevity in this example)

    public AccountResponse(Long accountId, String accountNumber, String accountHolderName) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
    }

    // Getters and Setters:
    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
}
