package com.BankMngmt.bank.acount.management.application.port.out;

import com.BankMngmt.bank.acount.management.domain.model.Permission;
import java.util.List;

public interface PermissionRepository {
    Permission save(Permission permission);
    Permission findById(Long id);
    List<Permission> findAll();
}
