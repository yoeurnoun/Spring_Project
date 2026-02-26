package com.yoeurnoun.customers.serviceImpl;

import com.yoeurnoun.customers.controller.CustomerResponse;
import com.yoeurnoun.customers.dto.CustomerDto;
import com.yoeurnoun.customers.mapper.CustomerMapper;
import com.yoeurnoun.customers.service.CustomerService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }

    @Override
    public List<CustomerResponse> findCustomerList() {

        return customerMapper.findCustomerList();
    }

    @Override
    public CustomerResponse findCustomerByNo(String customerNo) {
        CustomerDto dto = customerMapper.findCustomerByNo(customerNo);
        if (dto == null){
            return null;
        }
        //Prepare outputData
        CustomerResponse response = new CustomerResponse();
        response.setCustomerNo(dto.getCustomerNo());
        response.setLastName(dto.getLastName());
        response.setFirstName(dto.getFirstName());
        response.setGender(dto.getGender());
        response.setDateOfBirth(dto.getDateOfBirth());
        response.setAddress(dto.getAddress());
        response.setResidentType(dto.getResidentType());
        response.setCustomerType(dto.getCustomerType());
        response.setCustomerStatus(dto.getCustomerStatus());
        response.setPhoneNo(dto.getPhoneNo());
        response.setCustomerName(dto.getCustomerName());
        response.setRegisterBy(dto.getRegisterBy());
        response.setRegisterBranch(dto.getRegisterBranch());

        return response;
    }

    @Override
    public CustomerDto registerNewCustomer(CustomerDto dto) {
        if (dto.getFirstName() == null || dto.getFirstName().trim().isEmpty()) {
            throw new RuntimeException("Customer First Name cannot be empty.");
        }

        // Logic to save the DTO to PostgreSQL database
         customerMapper.registerNewCustomer(dto);

        return null;
    }

    @Override
    public boolean updateCustomer(CustomerDto dto) {
        return customerMapper.updateCustomer(dto);
    }
}