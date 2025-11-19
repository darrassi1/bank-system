package com.BankMngmt.bank.acount.management.domain.model;

import java.math.BigDecimal;

public class BankAccount {
    private Long id;
    private String accountNumber;
    private BigDecimal balance;
    private Currency currency;
    private User owner;

    public BankAccount() {}

    public BankAccount(Long id, String accountNumber, BigDecimal balance, Currency currency, User owner) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.currency = currency;
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }
}
