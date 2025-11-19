package com.BankMngmt.bank.acount.management.application.service;

import com.BankMngmt.bank.acount.management.application.port.in.TransactionService;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class TransactionServiceImpl implements TransactionService {
    @Override
    public void localTransaction(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        // Business logic for local transaction
    }

    @Override
    public void forexTransaction(Long fromAccountId, Long toAccountId, BigDecimal amount, String targetCurrency) {
        // Business logic for forex transaction
    }
}
