package com.banking.account.controller;

import com.banking.account.service.AccountService;
import com.banking.sharedlib.dto.request.TnxDTORequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/test")
    public String test() {
        return "AccountController";
    }

    @PostMapping("/transfer")
    public ResponseEntity transfer(TnxDTORequest tnxDTORequest) {
        return accountService.transfer(tnxDTORequest);
    }
}
