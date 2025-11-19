package com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.repository;

import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionJpaRepository extends JpaRepository<PermissionEntity, Long> {
}
