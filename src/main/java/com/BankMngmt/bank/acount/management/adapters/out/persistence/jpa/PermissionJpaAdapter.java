package com.BankMngmt.bank.acount.management.infrastructure.persistence.jpa;

import com.BankMngmt.bank.acount.management.application.port.out.PermissionRepository;
import com.BankMngmt.bank.acount.management.domain.model.Permission;
import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.entity.PermissionEntity;
import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.repository.PermissionJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class PermissionJpaAdapter implements PermissionRepository {
    private final PermissionJpaRepository permissionJpaRepository;

    public PermissionJpaAdapter(PermissionJpaRepository permissionJpaRepository) {
        this.permissionJpaRepository = permissionJpaRepository;
    }

    @Override
    public Permission save(Permission permission) {
        PermissionEntity entity = new PermissionEntity();
        entity.setName(permission.getName());
        entity.setDescription(permission.getDescription());
        PermissionEntity saved = permissionJpaRepository.save(entity);
        return new Permission(saved.getId(), saved.getName(), saved.getDescription());
    }

    @Override
    public Permission findById(Long id) {
        return permissionJpaRepository.findById(id)
            .map(entity -> new Permission(entity.getId(), entity.getName(), entity.getDescription()))
            .orElse(null);
    }

    @Override
    public List<Permission> findAll() {
        List<PermissionEntity> entities = permissionJpaRepository.findAll();
        return entities.stream()
            .map(entity -> new Permission(entity.getId(), entity.getName(), entity.getDescription()))
            .toList();
    }
}
