package com.fintech.statusprogression;

import com.fintech.statusprogression.application.TransactionService;
import com.fintech.statusprogression.core.Transaction;
import com.fintech.statusprogression.infrastructure.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TransactionServiceTest {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    void testReceiveTransaction() {
        Transaction transaction = transactionService.receiveTransaction("OP123", "CHANNEL1");
        assertNotNull(transaction);
        assertEquals("OP123", transaction.operationNumber());
        assertEquals("CHANNEL1", transaction.originChannel());
        assertEquals("RECEIVED", transaction.status());
    }

    @Test
    void testValidateTransaction() {
        Transaction transaction = new Transaction(UUID.randomUUID(), "OP123", "CHANNEL1", "RECEIVED");
        transactionRepository.save(transaction);
        Transaction validatedTransaction = transactionService.validateTransaction(transaction);
        assertEquals("VALIDATED", validatedTransaction.status());
    }

    @Test
    void testProcessTransaction() {
        Transaction transaction = new Transaction(UUID.randomUUID(), "OP123", "CHANNEL1", "VALIDATED");
        transactionRepository.save(transaction);
        Transaction processedTransaction = transactionService.processTransaction(transaction);
        assertEquals("PROCESSED", processedTransaction.status());
    }
}