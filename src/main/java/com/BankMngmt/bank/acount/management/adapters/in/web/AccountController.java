package com.BankMngmt.bank.acount.management.adapters.in.web;

import com.BankMngmt.bank.acount.management.application.port.in.AccountService;
import com.BankMngmt.bank.acount.management.domain.model.BankAccount;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public BankAccount createAccount(@RequestBody BankAccount account) {
        return accountService.createAccount(account);
    }

    @GetMapping("/{id}")
    public BankAccount getAccount(@PathVariable Long id) {
        return accountService.findAccountById(id);
    }

    @GetMapping("/user/{userId}")
    public List<BankAccount> getAccountsByUser(@PathVariable Long userId) {
        return accountService.findAccountsByUserId(userId);
    }
}
