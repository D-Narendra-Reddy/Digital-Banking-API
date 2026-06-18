package com.nani.Banking.API.dto;

import com.nani.Banking.API.enums.TransactionType;

import java.time.LocalDateTime;

public class TransactionResponseDto {

    private Long id;

    private Double amount;

    private TransactionType transactionType;

    private String description;

    private LocalDateTime localDateTime;

    public TransactionResponseDto() {
    }

    public TransactionResponseDto(Long id, Double amount, TransactionType transactionType, String description, LocalDateTime localDateTime) {
        this.id = id;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.localDateTime = localDateTime;
    }

    public Long getId() {
        return id;
    }

    public Double getAmount() {
        return amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }
}
