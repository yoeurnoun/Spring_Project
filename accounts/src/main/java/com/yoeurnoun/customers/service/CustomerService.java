package com.yoeurnoun.customers.service;

import com.yoeurnoun.accounts.controller.AccountResponse;
import com.yoeurnoun.customers.controller.CustomerResponse;

import javax.security.auth.login.AccountNotFoundException;

public interface CustomerService {
    CustomerResponse getCustomerDetails(Long customerId) throws AccountNotFoundException;
}