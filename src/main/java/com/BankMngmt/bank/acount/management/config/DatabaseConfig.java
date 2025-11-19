package com.BankMngmt.bank.acount.management.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.BankMngmt.bank.acount.management.adapters.out.persistence.jpa.repository")
@EnableMongoRepositories(basePackages = "com.BankMngmt.bank.acount.management.adapters.out.persistence.mongo.repository")
public class DatabaseConfig {
    // Additional configuration if needed
}
