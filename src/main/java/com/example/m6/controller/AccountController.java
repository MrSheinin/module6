package com.example.m6.controller;

import com.example.m6.model.dto.AccountRequestDto;
import com.example.m6.model.dto.AccountResponseDto;
import com.example.m6.model.dto.TransactionResponseDto;
import com.example.m6.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponseDto> createAnAccount(@Valid @RequestBody AccountRequestDto accountRequestDto){
        AccountResponseDto created = accountService.createNewAccount(accountRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDto> getAccountById (@PathVariable Long id){
        return ResponseEntity.ok(accountService.getAccountById(id));
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionResponseDto>> getTransactionsByAccountId (@PathVariable Long id){
        return ResponseEntity.ok(accountService.getAllTransactionsByAccountId(id));
    }
}
