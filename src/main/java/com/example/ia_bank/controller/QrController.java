package com.example.ia_bank.controller;

import com.example.ia_bank.dto.QrGenerateRequest;
import com.example.ia_bank.dto.QrPayRequest;
import com.example.ia_bank.model.Account;
import com.example.ia_bank.model.Transaction;
import com.example.ia_bank.repository.AccountRepository;
import com.example.ia_bank.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/qr")
public class QrController {

    private final TransactionService transactionService;
    private final AccountRepository accountRepository;

    public QrController(TransactionService transactionService, AccountRepository accountRepository) {
        this.transactionService = transactionService;
        this.accountRepository = accountRepository;
    }

    @PostMapping("/generate")
    public ResponseEntity<QrPayRequest> generateQrCode(@RequestBody QrGenerateRequest request) {
        // In a real application, this would generate a QR code image.
        // Here, we just return the payload that the QR code would contain.
        QrPayRequest payload = new QrPayRequest();
        payload.setDestinationAccountId(request.getDestinationAccountId());
        payload.setAmount(request.getAmount());
        // The payerUserId would be set by the app reading the QR code.
        return ResponseEntity.ok(payload);
    }

    @PostMapping("/pay")
    public ResponseEntity<Transaction> payWithQrCode(@RequestBody QrPayRequest request) {
        Account senderAccount = accountRepository.findByUserId(request.getPayerUserId())
                .orElseThrow(() -> new RuntimeException("Payer account not found"));

        Transaction transaction = transactionService.processPayment(
                senderAccount.getId(),
                request.getDestinationAccountId(),
                request.getAmount()
        );

        return ResponseEntity.ok(transaction);
    }
}
