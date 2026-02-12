/**
 * 
 */
package com.yoeurnoun.accounts.serviceImpl;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.stereotype.Service;

import com.yoeurnoun.accounts.controller.AccountResponse;
import com.yoeurnoun.accounts.service.AccountService;

import lombok.AllArgsConstructor;

/**
 * 
 */
@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService{

	@Override
    public AccountResponse getAccountDetails(Long accountId) throws AccountNotFoundException {

        // --- CODING TEST MOCK DATA ---
        if (accountId.equals(123L)) {
            return new AccountResponse(123L, "9876543210", "John Doe");
        } else if ( accountId.equals(124L) ){
        	return new AccountResponse(124L, "0966469989", "John Week");
        }else {          
        	throw new AccountNotFoundException("Not Found AccountID:"+accountId);
        }
    }

}
