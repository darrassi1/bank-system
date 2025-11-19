package com.BankMngmt.bank.acount.management.application.port.in;

import com.BankMngmt.bank.acount.management.domain.model.BankAccount;
import java.util.List;

public interface AccountService {
    BankAccount createAccount(BankAccount account);
    BankAccount findAccountById(Long accountId);
    List<BankAccount> findAccountsByUserId(Long userId);
}
