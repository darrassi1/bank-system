package com.BankMngmt.bank.acount.management.application.port.in;

import java.io.File;

public interface StatementService {
    File generateStatementPdf(Long accountId);
}
