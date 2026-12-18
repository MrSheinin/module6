package com.example.m6.service;

import com.example.m6.model.db.AccountStorage;
import com.example.m6.model.db.TransactionStorage;
import com.example.m6.model.dto.AccountRequestDto;
import com.example.m6.model.dto.AccountResponseDto;
import com.example.m6.model.dto.TransactionResponseDto;
import com.example.m6.model.entity.Account;
import com.example.m6.model.entity.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class AccountService {

    private static final String IBAN_PREFIX = "LV00BANK";
    private static final BigDecimal BASIC_BALANCE = BigDecimal.valueOf(1000);

    private final AccountStorage accountStorage;
    private final TransactionStorage transactionStorage;

    public AccountResponseDto createNewAccount(AccountRequestDto accountRequestDto) {
        Account account = Account.builder()
                .ownerName(accountRequestDto.ownerName())
                .iban(generateIban())
                .balance(BASIC_BALANCE)
                .build();

        return mapToAccountResponseDto(accountStorage.save(account));
    }

    public AccountResponseDto getAccountById(Long id) {

        Account response = accountStorage.findById(id).orElseThrow(
                () -> new NoSuchElementException("Account not found: " + id)
        );

        return mapToAccountResponseDto(response);
    }

    public List<TransactionResponseDto> getAllTransactionsByAccountId(Long id) {

        Account account = accountStorage.findById(id).orElseThrow(
                () -> new NoSuchElementException("Account not found: " + id)
        );

        return transactionStorage.findAllByAccountId(account.getId()).stream()
                .map(this::mapToTransactionResponseDto)
                .toList();
    }

    //HELPERS

    private String generateIban(){
        String generatedNumbers = String.format("%013d", ThreadLocalRandom.current().nextLong(0L, 10_000_000_000_000L));
        return IBAN_PREFIX + generatedNumbers;
    }


    private AccountResponseDto mapToAccountResponseDto(Account account){
        return AccountResponseDto.builder()
                .id(account.getId())
                .ownerName(account.getOwnerName())
                .iban(account.getIban())
                .balance(account.getBalance())
                .build();
    }

    private TransactionResponseDto mapToTransactionResponseDto(Transaction transaction) {
        return TransactionResponseDto.builder()
                .id(transaction.getId())
                .accountId(transaction.getAccountId())
                .type(transaction.getType())
                .amount(transaction.getAmount())
                .createdAt(transaction.getCreatedAt())
                .note(transaction.getNote())
                .build();
    }
}