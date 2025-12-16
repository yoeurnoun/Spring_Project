package com.yoeurnoun.accounts.service;

import com.yoeurnoun.accounts.controller.AccountResponse;

public interface AccountService {
	AccountResponse getAccountDetails(Long accountId);
}
