package com.BankMngmt.bank.acount.management.adapters.out.persistence.mongo.repository;

import com.BankMngmt.bank.acount.management.adapters.out.persistence.mongo.document.TransactionDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface TransactionMongoRepository extends MongoRepository<TransactionDocument, String> {
    List<TransactionDocument> findByFromAccountIdOrToAccountId(Long fromAccountId, Long toAccountId);
}
