package com.BankMngmt.bank.acount.management.application.service;

import com.BankMngmt.bank.acount.management.application.port.in.StatementService;
import org.springframework.stereotype.Service;
import java.io.File;

@Service
public class StatementServiceImpl implements StatementService {
    @Override
    public File generateStatementPdf(Long accountId) {
        // PDF generation logic
        return null;
    }
}
