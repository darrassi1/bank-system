package com.BankMngmt.bank.acount.management.application.port.in;

import com.BankMngmt.bank.acount.management.domain.model.BankAccount;
import java.math.BigDecimal;

public interface TransactionService {
    void localTransaction(Long fromAccountId, Long toAccountId, BigDecimal amount);
    void forexTransaction(Long fromAccountId, Long toAccountId, BigDecimal amount, String targetCurrency);
}
