package com.nani.Banking.API.exception;

public class InsufficientBalanceException extends RuntimeException{
        public InsufficientBalanceException(String message){
            super(message);
        }
}
