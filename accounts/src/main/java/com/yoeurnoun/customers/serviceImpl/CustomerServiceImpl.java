package com.yoeurnoun.customers.serviceImpl;

import com.yoeurnoun.accounts.controller.AccountResponse;
import com.yoeurnoun.customers.controller.CustomerResponse;
import com.yoeurnoun.customers.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.security.auth.login.AccountNotFoundException;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    @Override
    public CustomerResponse getCustomerDetails(Long customerId) throws AccountNotFoundException {
        // --- CODING TEST MOCK DATA ---
        if (customerId.equals(12333L)) {
            return new CustomerResponse(12333L, "9876543210", "John Doe");
        } else if ( customerId.equals(12334L) ){
            return new CustomerResponse(12334L, "0966469989", "John Week");
        }else {
            throw new AccountNotFoundException("Not Found AccountID:"+customerId);
        }
        //return null;
    }
}
