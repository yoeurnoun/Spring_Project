/**
 * 
 */
package com.yoeurnoun.accounts.serviceImpl;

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
    public AccountResponse getAccountDetails(Long accountId) {
        // --- REAL-WORLD SCENARIO ---
        // 1. Call the repository/DAO to fetch the Account Entity from the database.
        // 2. Handle cases where the account is not found (throw an exception).
        // 3. Use the Mapper to convert the Entity to an AccountResponse DTO.

        // --- CODING TEST MOCK DATA ---
        if (accountId.equals(123L)) {
            return new AccountResponse(123L, "9876543210", "John Doe");
        } else {
            // In a real application, you'd throw an exception like ResourceNotFoundException
            return new AccountResponse(accountId, "0000000000", "Account Not Found");
        }
    }

}
