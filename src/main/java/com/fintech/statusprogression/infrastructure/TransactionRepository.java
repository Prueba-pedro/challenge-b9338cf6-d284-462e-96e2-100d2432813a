package com.fintech.statusprogression.infrastructure;

import com.fintech.statusprogression.core.Transaction;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TransactionRepository {
    private final Map<UUID, Transaction> transactions = new ConcurrentHashMap<>();

    public Transaction save(Transaction transaction) {
        transactions.put(transaction.id(), transaction);
        return transaction;
    }

    public Transaction findByOperationNumberAndOriginChannel(String operationNumber, String originChannel) {
        return transactions.values().stream()
               .filter(t -> t.operationNumber().equals(operationNumber) && t.originChannel().equals(originChannel))
               .findFirst()
               .orElse(null);
    }
}


src/main/java/com/fintech/statusprogression/application/TransactionService.java