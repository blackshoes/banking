package com.banking.account.exception;

import com.banking.sharedlib.exception.BaseServiceException;

public class InsufficientBalanceException extends BaseServiceException {
    public InsufficientBalanceException(Long accountId, java.math.BigDecimal amount) {
        super("Insufficient balance for account " + accountId + " to transfer " + amount, 400);
    }
}
