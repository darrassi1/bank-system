package com.BankMngmt.bank.acount.management.adapters.in.web;

import com.BankMngmt.bank.acount.management.application.port.in.StatementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.File;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import java.nio.file.Files;

@RestController
@RequestMapping("/api/statements")
public class StatementController {
    private final StatementService statementService;

    public StatementController(StatementService statementService) {
        this.statementService = statementService;
    }

    @GetMapping("/pdf/{accountId}")
    public ResponseEntity<byte[]> getStatementPdf(@PathVariable Long accountId) throws Exception {
        File pdf = statementService.generateStatementPdf(accountId);
        byte[] contents = Files.readAllBytes(pdf.toPath());
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", pdf.getName());
        return ResponseEntity.ok().headers(headers).body(contents);
    }
}
