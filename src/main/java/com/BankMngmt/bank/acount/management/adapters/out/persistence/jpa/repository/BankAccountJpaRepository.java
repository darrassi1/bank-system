package com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.repository;

import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.entity.BankAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BankAccountJpaRepository extends JpaRepository<BankAccountEntity, Long> {
    List<BankAccountEntity> findByOwnerId(Long ownerId);
}
