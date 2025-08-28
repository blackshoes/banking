package com.banking.transaction.service;

import com.banking.sharedlib.dto.request.TnxDTORequest;
import com.banking.transaction.service.external.AccountClient;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    private final AccountClient accountClient;

    public TransactionService(AccountClient accountClient) {
        this.accountClient = accountClient;
    }

    public void transfer(TnxDTORequest tnxDTORequest) {
        accountClient.transfer(tnxDTORequest);
    }
}
