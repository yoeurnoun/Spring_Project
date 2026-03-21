package com.yoeurnoun.customers.controller;
import com.yoeurnoun.customers.common.ApiResponse;
import com.yoeurnoun.customers.dto.CustomerDto;
import com.yoeurnoun.customers.service.CustomerService;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class CustomerInfo {

    private final CustomerService customerService;

    public CustomerInfo(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/api/auth/customerInquiry")
    public HttpEntity<List<CustomerResponse>> getCustomerDetails(@RequestBody Map<String, Object> payload) {

        List<CustomerResponse> customerList = customerService.findCustomerList();

        return new ResponseEntity<>(customerList, HttpStatus.OK);
    }

    @PostMapping("/api/auth/customerInquiryByNo")
    public ResponseEntity<CustomerResponse> getCustomerById(@RequestBody Map<String, Object> payload) {

        String customerNo = payload.get("customerNo").toString();

        CustomerResponse customer = customerService.findCustomerByNo(customerNo);

        if (customer != null) {
            return new ResponseEntity<>(customer, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/api/auth/registerCustomer")
    public ResponseEntity<?> registerCustomer(@RequestBody CustomerDto customerDto) {
        // Check condition: Verify if the input is empty or null
        if (customerDto == null) {
            return new ResponseEntity<>("Customer data is required", HttpStatus.BAD_REQUEST);
        }
        String firstName = customerDto.getFirstName() != null ? customerDto.getFirstName() : "";
        String lastName = customerDto.getLastName() != null ? customerDto.getLastName() : "";
        customerDto.setCustomerName(firstName + " " + lastName);
        // Call service to process registration
        CustomerDto customerInfo = customerService.registerNewCustomer(customerDto);
        // Create the success message
        ApiResponse<CustomerDto> finalOutput = new ApiResponse<>(
                "Customer registered successfully with CustomerNo: " + customerDto.getCustomerNo(),
                HttpStatus.CREATED.value(),
                customerDto
        );
        String customerName = customerDto.getFirstName()+' '+ customerDto.getLastName();
        System.out.println("customerName: "+customerName);
        return new ResponseEntity<>(finalOutput, HttpStatus.CREATED);
    }

    @PutMapping("/api/auth/updateCustomer")
    public ResponseEntity<?> updateCustomer(@RequestBody CustomerDto customerDto) {

        if( customerDto.getCustomerNo() == null ){
            return new ResponseEntity<>("Customer Number is required", HttpStatus.BAD_REQUEST);
        }

        try {
            boolean isUpdated = customerService.updateCustomer(customerDto);

            if (isUpdated) {
                return new ResponseEntity<>("Customer updated successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Customer not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error updating customer: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
