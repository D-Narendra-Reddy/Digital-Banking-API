package com.nani.Banking.API.comtroller;

import com.nani.Banking.API.dto.TransactionResponseDto;
import com.nani.Banking.API.service.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;


@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(
            TransactionService service) {

        this.service = service;
    }

    @GetMapping
    public List<TransactionResponseDto>
    getAllTransactions() {

        return service.getAllTransactions();
    }

    @GetMapping("/account/{accountId}")
    public List<TransactionResponseDto>
    getTransactionsByAccount(
            @PathVariable Long accountId) {

        return service.getTransactionsByAccount(
                accountId);
    }
}
