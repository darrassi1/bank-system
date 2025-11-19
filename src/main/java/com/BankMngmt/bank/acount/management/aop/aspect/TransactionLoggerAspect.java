package com.BankMngmt.bank.acount.management.aop.aspect;

import com.BankMngmt.bank.acount.management.aop.annotation.LogTransaction;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionLoggerAspect {
    @Pointcut("@annotation(com.BankMngmt.bank.acount.management.aop.annotation.LogTransaction)")
    public void logTransactionPointcut() {}

    @AfterReturning(pointcut = "logTransactionPointcut()", returning = "result")
    public void logTransaction(Object result) {
        // Logic to log transaction details to MongoDB
    }
}
