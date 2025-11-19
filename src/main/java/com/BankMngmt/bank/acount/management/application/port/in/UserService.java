package com.BankMngmt.bank.acount.management.application.port.in;

import com.BankMngmt.bank.acount.management.domain.model.User;

public interface UserService {
    User registerUser(User user);
    void blockUser(Long userId);
    void unblockUser(Long userId);
    User findById(Long userId);
}
