package com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.repository;

import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleJpaRepository extends JpaRepository<RoleEntity, Long> {
}
