package com.example.m6.model.db;

import com.example.m6.model.entity.Account;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class AccountStorage implements InMemoryStorage<Account>{

    private final Map<Long, Account> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public Account save(Account account) {
        if (account.getId() == null){
            Long newId = idGenerator.incrementAndGet();
            account.setId(newId);
        }
        storage.put(account.getId(), account);
        return account;
    }

    public Optional<Account> findById(Long id){
        return Optional.ofNullable(storage.get(id));
    }
}
