package com.unibuc.management.service;

import com.unibuc.management.entity.Transaction;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionService {

    Transaction createTransaction(Long subscriptionId, LocalDateTime transactionDate);

    Optional<Transaction> getTransactionById(Long id);

    List<Transaction> getTransactionsBySubscriptionId(Long subscriptionId);

    void deleteTransaction(Long id);
}

