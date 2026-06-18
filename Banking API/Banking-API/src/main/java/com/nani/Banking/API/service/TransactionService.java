package com.nani.Banking.API.service;

import com.nani.Banking.API.dto.TransactionResponseDto;
import com.nani.Banking.API.entity.Transaction;
import com.nani.Banking.API.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(
            TransactionRepository repository){
        this.repository=repository;
    }

    public List<TransactionResponseDto> getAllTransactions(){
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<TransactionResponseDto> getTransactionsByAccount(Long accountId){
        return repository.findByAccountId(accountId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    private TransactionResponseDto
    mapToDto(Transaction transaction) {

        return new TransactionResponseDto(
                transaction.getId(),
                transaction.getAmount(),
                transaction.getTransactionType(),
                transaction.getDescription(),
                transaction.getTransactionDate()
        );
    }
}
