package com.BankMngmt.bank.acount.management.application.service;

import com.BankMngmt.bank.acount.management.application.port.in.AccountService;
import com.BankMngmt.bank.acount.management.application.port.out.AccountRepository;
import com.BankMngmt.bank.acount.management.domain.model.BankAccount;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public BankAccount createAccount(BankAccount account) {
        return accountRepository.save(account);
    }

    @Override
    public BankAccount findAccountById(Long accountId) {
        return accountRepository.findById(accountId);
    }

    @Override
    public List<BankAccount> findAccountsByUserId(Long userId) {
        return accountRepository.findByUserId(userId);
    }
}
