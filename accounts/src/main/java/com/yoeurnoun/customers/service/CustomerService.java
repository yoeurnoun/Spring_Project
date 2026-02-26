package com.yoeurnoun.customers.service;

import com.yoeurnoun.customers.controller.CustomerResponse;
import com.yoeurnoun.customers.dto.CustomerDto;

import javax.security.auth.login.AccountNotFoundException;
import java.util.List;

public interface CustomerService {
    List<CustomerResponse> findCustomerList();

    CustomerResponse findCustomerByNo(String customerNo);

    CustomerDto registerNewCustomer(CustomerDto dto);

    boolean updateCustomer(CustomerDto dto);
}