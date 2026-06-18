package com.nani.Banking.API.exception;

public class AccountBlockedException extends RuntimeException{

    public  AccountBlockedException(String message){
         super(message);
    }
}
