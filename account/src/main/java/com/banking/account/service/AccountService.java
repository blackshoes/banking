package com.banking.account.service;

import com.banking.account.exception.InsufficientBalanceException;
import com.banking.account.repository.AccountRepository;
import com.banking.account.exception.AccountNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.banking.sharedlib.dto.request.TnxDTORequest;

import org.apache.log4j.Logger;


@Service
public class AccountService {
    private static Logger LOGGER = Logger.getLogger(AccountService.class);

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public ResponseEntity transfer(TnxDTORequest tnxDTORequest ) {
        LOGGER.info("AccountService Starting transfer method");
        Long fromAccountId = tnxDTORequest.getFromAccountId();
        Long toAccountId = tnxDTORequest.getToAccountId();
        var amount = tnxDTORequest.getAmount();

        var fromAcc = accountRepository.findById(fromAccountId).orElseThrow(
                () -> new AccountNotFoundException(fromAccountId)
        );
        var toAcc = accountRepository.findById(toAccountId).orElseThrow(
                () -> new AccountNotFoundException(toAccountId)
        );

        var fromBalance = fromAcc.getBalance();
        if (fromBalance.compareTo(amount) < 0) {
            throw new InsufficientBalanceException(fromAccountId, fromBalance);
        }
        fromBalance = fromBalance.subtract(amount);
        var toBalance = toAcc.getBalance().add(amount);
        LOGGER.info("AccountService fromBalance: " + fromBalance + " toBalance: " + toBalance);

        accountRepository.updateAccount(fromBalance, fromAccountId);
        accountRepository.updateAccount(toBalance, toAccountId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
