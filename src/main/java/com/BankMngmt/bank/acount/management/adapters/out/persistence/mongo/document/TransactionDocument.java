package com.BankMngmt.bank.acount.management.adapters.out.persistence.mongo.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "transactions")
public class TransactionDocument {
    @Id
    private String id;
    private Long fromAccountId;
    private Long toAccountId;
    private BigDecimal amount;
    private String currency;
    private String type; // local or forex
    private LocalDateTime timestamp;
    private String status;
    private String details;

    // Getters, setters, constructors
}
