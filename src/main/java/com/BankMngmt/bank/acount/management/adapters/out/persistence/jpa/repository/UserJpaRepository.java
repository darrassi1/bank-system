package com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.repository;

import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {
    // Custom queries if needed
}
