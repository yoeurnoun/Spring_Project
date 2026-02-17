package com.yoeurnoun.customers.controller;
import com.yoeurnoun.customers.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.security.auth.login.AccountNotFoundException;
import java.util.Map;

@RestController
public class CustomerInquiry {


    @Autowired
    private CustomerService customerService;
    // Dependency Injection: Spring will inject the AccountServiceImpl here
    public CustomerInquiry(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/customer")
    public ResponseEntity<CustomerResponse> getCustomerDetails(@RequestBody Map<String, Object> payload) throws AccountNotFoundException {

        // Extract the ID from the map and cast it
        Long customerId = Long.valueOf(payload.get("customerId").toString());
        CustomerResponse customer = customerService.getCustomerDetails(customerId);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }
}
