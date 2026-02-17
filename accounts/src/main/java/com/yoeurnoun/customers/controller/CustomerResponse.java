package com.yoeurnoun.customers.controller;

import lombok.Getter;

@Getter
public class CustomerResponse {
    // Getters and Setters:
    private Long customerId;
    private String customerNumber;
    private String customerName;

    // Constructors, Getters, and Setters (omitted for brevity in this example)

    public CustomerResponse(Long customerId, String customerNumber, String customerName) {
        this.customerId = customerId;
        this.customerNumber = customerNumber;
        this.customerName = customerName;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}
