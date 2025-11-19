package com.BankMngmt.bank.acount.management.application.port.out;

import com.BankMngmt.bank.acount.management.domain.model.User;

public interface UserRepository {
    User save(User user);
    User findById(Long id);
    void blockUser(Long id);
    void unblockUser(Long id);
}
