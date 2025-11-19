package com.BankMngmt.bank.acount.management.application.port.out;

import com.BankMngmt.bank.acount.management.domain.model.BankAccount;
import java.util.List;

public interface AccountRepository {
    BankAccount save(BankAccount account);
    BankAccount findById(Long id);
    List<BankAccount> findByUserId(Long userId);
}
