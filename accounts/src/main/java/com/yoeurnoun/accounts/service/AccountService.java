package com.yoeurnoun.accounts.service;

import javax.security.auth.login.AccountNotFoundException;

import com.yoeurnoun.accounts.controller.AccountResponse;

public interface AccountService {
	AccountResponse getAccountDetails(Long accountId) throws AccountNotFoundException;
}
