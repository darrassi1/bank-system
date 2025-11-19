package com.BankMngmt.bank.acount.management.infrastructure.persistence.jpa;

import com.BankMngmt.bank.acount.management.application.port.out.UserRepository;
import com.BankMngmt.bank.acount.management.domain.model.User;
import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.entity.UserEntity;
import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.repository.UserJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class UserJpaAdapter implements UserRepository {
    private final UserJpaRepository userJpaRepository;

    public UserJpaAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public User save(User user) {
        // Map User to UserEntity, save, then map back
        // ...mapping logic...
        return user;
    }

    @Override
    public User findById(Long id) {
        // ...mapping logic...
        return null;
    }

    @Override
    public void blockUser(Long id) {
        // ...logic to block user...
    }

    @Override
    public void unblockUser(Long id) {
        // ...logic to unblock user...
    }
}
