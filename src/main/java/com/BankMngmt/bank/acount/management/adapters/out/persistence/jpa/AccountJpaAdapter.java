package com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa;

import com.BankMngmt.bank.acount.management.application.port.out.AccountRepository;
import com.BankMngmt.bank.acount.management.domain.model.BankAccount;
import com.BankMngmt.bank.acount.management.domain.model.Currency;
import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.entity.BankAccountEntity;
import com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.repository.BankAccountJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class AccountJpaAdapter implements AccountRepository {
    private final BankAccountJpaRepository bankAccountJpaRepository;

    public AccountJpaAdapter(BankAccountJpaRepository bankAccountJpaRepository) {
        this.bankAccountJpaRepository = bankAccountJpaRepository;
    }

    @Override
    public BankAccount save(BankAccount account) {
        BankAccountEntity entity = new BankAccountEntity();
        entity.setAccountNumber(account.getAccountNumber());
        entity.setBalance(account.getBalance());
        entity.setCurrency(account.getCurrency().name());
        // Owner mapping omitted for brevity; add if needed
        BankAccountEntity saved = bankAccountJpaRepository.save(entity);
        BankAccount result = new BankAccount();
        result.setId(saved.getId());
        result.setAccountNumber(saved.getAccountNumber());
        result.setBalance(saved.getBalance());
        result.setCurrency(Currency.valueOf(saved.getCurrency()));
        // Owner mapping omitted for brevity
        return result;
    }

    @Override
    public BankAccount findById(Long id) {
        return bankAccountJpaRepository.findById(id)
            .map(entity -> {
                BankAccount acc = new BankAccount();
                acc.setId(entity.getId());
                acc.setAccountNumber(entity.getAccountNumber());
                acc.setBalance(entity.getBalance());
                acc.setCurrency(Currency.valueOf(entity.getCurrency()));
                // Owner mapping omitted for brevity
                return acc;
            })
            .orElse(null);
    }

    @Override
    public List<BankAccount> findByUserId(Long userId) {
        List<BankAccountEntity> entities = bankAccountJpaRepository.findByOwnerId(userId);
        return entities.stream().map(entity -> {
            BankAccount acc = new BankAccount();
            acc.setId(entity.getId());
            acc.setAccountNumber(entity.getAccountNumber());
            acc.setBalance(entity.getBalance());
            acc.setCurrency(Currency.valueOf(entity.getCurrency()));
            // Owner mapping omitted for brevity
            return acc;
        }).toList();
    }
}
