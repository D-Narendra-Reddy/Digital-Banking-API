package com.nani.Banking.API.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse>
    handleAccountNotFound(
            AccountNotFoundException ex) {

        ErrorResponse error =
                new ErrorResponse(
                        ex.getMessage(),
                        404,
                        LocalDateTime.now());

        return new ResponseEntity<>(
                error,
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(
            InsufficientBalanceException.class)
    public ResponseEntity<ErrorResponse>
    handleBalanceException(
            InsufficientBalanceException ex) {

        ErrorResponse error =
                new ErrorResponse(
                        ex.getMessage(),
                        400,
                        LocalDateTime.now());

        return new ResponseEntity<>(
                error,
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(
            AccountBlockedException.class)
    public ResponseEntity<ErrorResponse>
    handleBlockedException(
            AccountBlockedException ex) {

        ErrorResponse error =
                new ErrorResponse(
                        ex.getMessage(),
                        403,
                        LocalDateTime.now());

        return new ResponseEntity<>(
                error,
                HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(
            MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse>
    handleValidationException(
            MethodArgumentNotValidException ex) {

        String errorMessage =
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage();

        ErrorResponse error =
                new ErrorResponse(
                        errorMessage,
                        400,
                        LocalDateTime.now());

        return new ResponseEntity<>(
                error,
                HttpStatus.BAD_REQUEST);
    }
}