package com.banking.account.exception;

import com.banking.sharedlib.exception.BaseServiceException;

public class AccountNotFoundException extends BaseServiceException {
    public AccountNotFoundException(Long accountId) {
        super("Account not found: " + accountId, 404);
    }
}


