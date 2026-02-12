/**
 * 
 */
package com.yoeurnoun.accounts.controller;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.yoeurnoun.accounts.service.AccountService;

/**
 * 
 */
@RestController
public class AccountController {

	@Autowired
	private AccountService accountService;
	// Dependency Injection: Spring will inject the AccountServiceImpl here
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/details")
    public ResponseEntity<AccountResponse> getAccountDetails(
            @RequestParam("accountId") Long accountId) throws AccountNotFoundException {
        
        // 1. Call the business logic layer
        AccountResponse account = accountService.getAccountDetails(accountId);
        
        // 2. Return the response with an HTTP status code
        // Use HttpStatus.OK (200) for a successful read operation
        return new ResponseEntity<>(account, HttpStatus.OK);
    }
}
