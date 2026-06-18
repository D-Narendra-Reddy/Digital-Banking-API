package com.nani.Banking.API.comtroller;

import java.util.*;
import com.nani.Banking.API.dto.AccountRequestDto;
import com.nani.Banking.API.dto.AccountResponseDto;
import com.nani.Banking.API.dto.TransferRequestDto;
import com.nani.Banking.API.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service){
        this.service=service;
    }

    @PostMapping
    public AccountResponseDto createAccount(
            @Valid
            @RequestBody AccountRequestDto dto){
        return service.createAccount(dto);
    }

    @GetMapping
    public List<AccountResponseDto>getAllAccounts(){
        return service.getAllAccounts();
    }

    @GetMapping("/{id}")
    public AccountResponseDto getAccount(@PathVariable Long id){
        return service.getAccount(id);
    }

    @PutMapping("/{id}/deposit")
    public AccountResponseDto deposit(
            @PathVariable Long id,
            @RequestParam Double amount) {

        return service.deposit(id, amount);
    }

    @PutMapping("/{id}/withdraw")
    public AccountResponseDto withdraw(
            @PathVariable Long id,
            @RequestParam Double amount) {

        return service.withdraw(id, amount);
    }

    @PutMapping("/transfer")
    public String transferMoney(
            @Valid
            @RequestBody TransferRequestDto dto) {

        return service.transferMoney(dto);
    }

    @PutMapping("/{id}/block")
    public String blockAccount(
            @PathVariable Long id) {

        return service.blockAccount(id);
    }

    @PutMapping("/{id}/activate")
    public String activateAccount(
            @PathVariable Long id) {

        return service.activateAccount(id);
    }
}
