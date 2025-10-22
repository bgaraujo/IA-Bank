package com.example.ia_bank.service;

import com.example.ia_bank.model.Account;
import com.example.ia_bank.model.Transaction;
import com.example.ia_bank.repository.AccountRepository;
import com.example.ia_bank.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final FraudDetectionService fraudDetectionService;

    public TransactionService(TransactionRepository transactionRepository, AccountRepository accountRepository, FraudDetectionService fraudDetectionService) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.fraudDetectionService = fraudDetectionService;
    }

    @Transactional
    public Transaction processPayment(Long senderAccountId, Long receiverAccountId, BigDecimal amount) {
        Account senderAccount = accountRepository.findById(senderAccountId).orElseThrow(() -> new RuntimeException("Sender account not found"));
        Account receiverAccount = accountRepository.findById(receiverAccountId).orElseThrow(() -> new RuntimeException("Receiver account not found"));

        if (senderAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        Transaction transaction = new Transaction();
        transaction.setSenderAccount(senderAccount);
        transaction.setReceiverAccount(receiverAccount);
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setStatus(Transaction.Status.PENDENTE);
        transactionRepository.save(transaction);

        if (fraudDetectionService.check(transaction)) {
            senderAccount.setBalance(senderAccount.getBalance().subtract(amount));
            receiverAccount.setBalance(receiverAccount.getBalance().add(amount));
            accountRepository.save(senderAccount);
            accountRepository.save(receiverAccount);
            transaction.setStatus(Transaction.Status.SUCESSO);
        } else {
            transaction.setStatus(Transaction.Status.FALHA);
        }

        return transactionRepository.save(transaction);
    }
}
