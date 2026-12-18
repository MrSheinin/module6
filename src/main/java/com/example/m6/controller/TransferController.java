package com.example.m6.controller;

import com.example.m6.model.dto.TransferRequestDto;
import com.example.m6.model.dto.TransferResponseDto;
import com.example.m6.service.TransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transfer")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<TransferResponseDto> createATransaction(@Valid @RequestBody TransferRequestDto request){
        TransferResponseDto created = transferService.createTransferTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}