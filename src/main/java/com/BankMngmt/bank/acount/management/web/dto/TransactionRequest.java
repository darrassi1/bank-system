package com.BankMngmt.bank.acount.management.web.dto;

import java.math.BigDecimal;

public class   TransactionRequest {
    public Long fromAccountId;
    public Long toAccountId;
    public BigDecimal amount;
    public String targetCurrency; // for forex
}
