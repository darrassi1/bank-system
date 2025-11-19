package com.BankMngmt.bank.acount.management.adapters.in.web;

import com.BankMngmt.bank.acount.management.application.port.in.TransactionService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/local")
    public void localTransaction(@RequestParam Long fromAccountId, @RequestParam Long toAccountId, @RequestParam BigDecimal amount) {
        transactionService.localTransaction(fromAccountId, toAccountId, amount);
    }

    @PostMapping("/forex")
    public void forexTransaction(@RequestParam Long fromAccountId, @RequestParam Long toAccountId, @RequestParam BigDecimal amount, @RequestParam String targetCurrency) {
        transactionService.forexTransaction(fromAccountId, toAccountId, amount, targetCurrency);
    }
}
