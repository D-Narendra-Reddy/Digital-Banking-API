package com.nani.Banking.API.dto;

import com.nani.Banking.API.enums.AccountStatus;

public class AccountResponseDto {

    private Long id;

    private String accountNumber;

    private String accountHolderName;

    private Double balance;

    private AccountStatus status;

    public AccountResponseDto() {
    }

    public AccountResponseDto(Long id, String accountNumber, String accountHolderName, Double balance, AccountStatus status) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public Double getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }
}
