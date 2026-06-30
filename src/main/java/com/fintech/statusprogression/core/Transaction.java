package com.fintech.statusprogression.core;

import java.util.UUID;

public record Transaction(UUID id, String operationNumber, String originChannel, String status) {
}


src/main/java/com/fintech/statusprogression/infrastructure/TransactionRepository.java