package com.nani.Banking.API.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class AccountRequestDto {

    @NotBlank(message = "Account holder name is required")
    private String accountHolderName;

    @PositiveOrZero(message = "Initial balance cannot be negative")
    private Double balance;

    public String getAccountHolderName(){
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName){
        this.accountHolderName=accountHolderName;
    }

    public Double getBalance(){
        return balance;
    }

    public void setBalance(Double balance){
        this.balance=balance;
    }
}
