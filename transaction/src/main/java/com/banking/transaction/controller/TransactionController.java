package com.banking.transaction.controller;

import com.banking.sharedlib.dto.request.TnxDTORequest;
import com.banking.transaction.service.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public String test(){
        return "test";
    }

    @PostMapping("/transfer")
    public void transfer(TnxDTORequest tnxDTORequest) {
        transactionService.transfer(tnxDTORequest);
    }
}
