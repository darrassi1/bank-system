package com.BankMngmt.bank.acount.management.application.service;

import com.BankMngmt.bank.acount.management.application.port.in.UserService;
import com.BankMngmt.bank.acount.management.application.port.out.UserRepository;
import com.BankMngmt.bank.acount.management.domain.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public void blockUser(Long userId) {
        userRepository.blockUser(userId);
    }

    @Override
    public void unblockUser(Long userId) {
        userRepository.unblockUser(userId);
    }

    @Override
    public User findById(Long userId) {
        return userRepository.findById(userId);
    }
}
