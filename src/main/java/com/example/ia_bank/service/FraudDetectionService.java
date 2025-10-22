package com.example.ia_bank.service;

import com.example.ia_bank.model.Transaction;
import org.springframework.stereotype.Service;

@Service
public class FraudDetectionService {

    /**
     * Simulates a fraud check on a transaction.
     * In a real-world scenario, this would involve a more complex logic,
     * possibly using a machine learning model.
     *
     * @param transaction The transaction to be checked.
     * @return true if the transaction is approved, false otherwise.
     */
    public boolean check(Transaction transaction) {
        // Placeholder for fraud detection logic. For now, all transactions are approved.
        return true;
    }
}
