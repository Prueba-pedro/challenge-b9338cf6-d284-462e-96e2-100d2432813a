package com.fintech.statusprogression.application;

import com.fintech.statusprogression.core.Transaction;
import com.fintech.statusprogression.infrastructure.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Transaction receiveTransaction(String operationNumber, String originChannel) {
        Transaction existingTransaction = transactionRepository.findByOperationNumberAndOriginChannel(operationNumber, originChannel);
        if (existingTransaction!= null) {
            return existingTransaction;
        }
        Transaction newTransaction = new Transaction(UUID.randomUUID(), operationNumber, originChannel, "RECEIVED");
        return transactionRepository.save(newTransaction);
    }

    public Transaction validateTransaction(Transaction transaction) {
        // Simulate validation process
        try {
            Thread.sleep(50); // Simulate latency
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        transaction.status("VALIDATED");
        return transactionRepository.save(transaction);
    }

    public Transaction processTransaction(Transaction transaction) {
        // Simulate processing with bureau of risks
        try {
            Thread.sleep(1000); // Simulate timeout
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        transaction.status("PROCESSED");
        return transactionRepository.save(transaction);
    }

    public Transaction confirmTransaction(Transaction transaction) {
        transaction.status("CONFIRMED");
        return transactionRepository.save(transaction);
    }

    public Transaction rejectTransaction(Transaction transaction) {
        transaction.status("REJECTED");
        return transactionRepository.save(transaction);
    }
}


src/main/resources/application.properties