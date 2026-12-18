package com.example.m6.service;

import com.example.m6.model.db.AccountStorage;
import com.example.m6.model.db.TransactionStorage;
import com.example.m6.model.dto.TransferRequestDto;
import com.example.m6.model.dto.TransferResponseDto;
import com.example.m6.model.entity.Account;
import com.example.m6.model.entity.Transaction;
import com.example.m6.model.entity.TransactionType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final AccountStorage accountStorage;
    private final TransactionStorage transactionStorage;

    public TransferResponseDto createTransferTransaction(TransferRequestDto transferRequestDto) {

        if (transferRequestDto.fromAccountId().equals(transferRequestDto.toAccountId())) {
            throw new IllegalArgumentException("Cannot transfer to the same Account");
        }

        Account accountFrom = accountStorage.findById(transferRequestDto.fromAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Source account not found"));
        Account accountTo = accountStorage.findById(transferRequestDto.toAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Target account not found"));

        if (accountFrom.getBalance().compareTo(transferRequestDto.amount()) < 0) {
            throw new IllegalStateException("Insufficient funds");
        }

        Transaction transactionFrom = Transaction.builder()
                .accountId(transferRequestDto.fromAccountId())
                .type(TransactionType.WITHDRAWAL)
                .amount(transferRequestDto.amount())
                .note(transferRequestDto.note())
                .build();

        Transaction transactionTo = Transaction.builder()
                .accountId(transferRequestDto.toAccountId())
                .type(TransactionType.DEPOSIT)
                .amount(transferRequestDto.amount())
                .note(transferRequestDto.note())
                .build();

        accountFrom.setBalance(accountFrom.getBalance().subtract(transferRequestDto.amount()));
        accountTo.setBalance(accountTo.getBalance().add(transferRequestDto.amount()));

        transactionStorage.save(transactionFrom);
        transactionStorage.save(transactionTo);
        return mapToTransferResponseDto(transactionFrom, transactionTo);
    }

    private TransferResponseDto mapToTransferResponseDto(Transaction transactionFrom, Transaction transactionTo) {
        return TransferResponseDto.builder()
                .id(UUID.randomUUID())
                .fromAccountId(transactionFrom.getAccountId())
                .toAccountId(transactionTo.getAccountId())
                .amount(transactionFrom.getAmount())
                .createdAt(Instant.now())
                .build();
    }
}