package com.BankMngmt.bank.acount.management.infrastructure.persistence.mongo;

import com.BankMngmt.bank.acount.management.adapters.out.persistence.mongo.document.TransactionDocument;
import com.BankMngmt.bank.acount.management.adapters.out.persistence.mongo.repository.TransactionMongoRepository;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class TransactionMongoAdapter {
    private final TransactionMongoRepository transactionMongoRepository;

    public TransactionMongoAdapter(TransactionMongoRepository transactionMongoRepository) {
        this.transactionMongoRepository = transactionMongoRepository;
    }

    public TransactionDocument save(TransactionDocument transaction) {
        return transactionMongoRepository.save(transaction);
    }

    public List<TransactionDocument> findByAccountId(Long accountId) {
        return transactionMongoRepository.findByFromAccountIdOrToAccountId(accountId, accountId);
    }
}
