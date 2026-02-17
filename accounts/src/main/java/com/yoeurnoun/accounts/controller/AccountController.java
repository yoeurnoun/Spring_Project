/**
 * 
 */
package com.yoeurnoun.accounts.controller;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.yoeurnoun.accounts.service.AccountService;

import java.util.Map;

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

    @PostMapping("/details")
    public ResponseEntity<AccountResponse> getAccountDetails(@RequestBody Map<String, Object> payload) throws AccountNotFoundException {

        // Extract the ID from the map and cast it
        Long accountId = Long.valueOf(payload.get("accountId").toString());
        AccountResponse account = accountService.getAccountDetails(accountId);
        return new ResponseEntity<>(account, HttpStatus.OK);
    }
}
