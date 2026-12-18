package com.example.m6.model.db;

import com.example.m6.model.entity.Transaction;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class TransactionStorage implements InMemoryStorage<Transaction> {
    private final Map<Long, Transaction> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public Transaction save(Transaction transaction) {
        if (transaction.getId() == null) {

            Long newId = idGenerator.incrementAndGet();
            Instant createdAt = Instant.now();

            transaction.setId(newId);
            transaction.setCreatedAt(createdAt);
        }
        storage.put(transaction.getId(), transaction);
        return transaction;
    }

    public Optional<Transaction> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<Transaction> findAllByAccountId(Long accountId) {
        List<Transaction> found = new ArrayList<>();
        storage.values()
                .forEach(
                transaction -> {
                        if (accountId.equals(transaction.getAccountId())) {
                        found.add(transaction);
                    }
                }
        );
        return found;
    }
}
