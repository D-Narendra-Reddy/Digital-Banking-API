package com.nani.Banking.API.service;


import com.nani.Banking.API.dto.AccountRequestDto;
import com.nani.Banking.API.dto.AccountResponseDto;
import com.nani.Banking.API.dto.TransferRequestDto;
import com.nani.Banking.API.entity.Account;
import com.nani.Banking.API.entity.Transaction;
import com.nani.Banking.API.enums.AccountStatus;
import com.nani.Banking.API.enums.TransactionType;
import com.nani.Banking.API.exception.AccountBlockedException;
import com.nani.Banking.API.exception.AccountNotFoundException;
import com.nani.Banking.API.exception.InsufficientBalanceException;
import com.nani.Banking.API.repository.AccountRepository;
import com.nani.Banking.API.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository,
                          TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    // ----------------------------------------------------
    // CREATE ACCOUNT
    // ----------------------------------------------------

    public AccountResponseDto createAccount(
            AccountRequestDto dto) {

        Account account = new Account();

        account.setAccountHolderName(
                dto.getAccountHolderName());

        account.setBalance(dto.getBalance());

        account.setStatus(AccountStatus.ACTIVE);

        account.setCreatedAt(LocalDateTime.now());

        account.setAccountNumber(generateAccountNumber());

        Account saved =
                accountRepository.save(account);

        return mapToResponse(saved);
    }

    // ----------------------------------------------------
    // GET ACCOUNT
    // ----------------------------------------------------

    public AccountResponseDto getAccount(Long id) {

        Account account =
                accountRepository.findById(id)
                        .orElseThrow(() ->
                                new AccountNotFoundException(
                                        "Account Not Found"));

        return mapToResponse(account);
    }

    // ----------------------------------------------------
    // GET ALL ACCOUNTS
    // ----------------------------------------------------

    public List<AccountResponseDto> getAllAccounts() {

        return accountRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ----------------------------------------------------
    // DEPOSIT
    // ----------------------------------------------------

    public AccountResponseDto deposit(
            Long accountId,
            Double amount) {

        Account account =
                accountRepository.findById(accountId)
                        .orElseThrow(() ->
                                new AccountNotFoundException(
                                        "Account Not Found"));

        if(account.getStatus()
                == AccountStatus.BLOCKED) {

            throw new AccountBlockedException(
                    "Account is Blocked");
        }

        account.setBalance(
                account.getBalance() + amount);

        accountRepository.save(account);

        saveTransaction(
                account,
                amount,
                TransactionType.DEPOSIT,
                "Amount Deposited");

        return mapToResponse(account);
    }

    // ----------------------------------------------------
    // WITHDRAW
    // ----------------------------------------------------

    public AccountResponseDto withdraw(
            Long accountId,
            Double amount) {

        Account account =
                accountRepository.findById(accountId)
                        .orElseThrow(() ->
                                new AccountNotFoundException(
                                        "Account Not Found"));

        if(account.getStatus()
                == AccountStatus.BLOCKED) {

            throw new AccountBlockedException(
                    "Account is Blocked");
        }

        if(account.getBalance() < amount) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance");
        }

        account.setBalance(
                account.getBalance() - amount);

        accountRepository.save(account);

        saveTransaction(
                account,
                amount,
                TransactionType.WITHDRAW,
                "Amount Withdrawn");

        return mapToResponse(account);
    }

    // ----------------------------------------------------
    // TRANSFER MONEY
    // ----------------------------------------------------

    @Transactional
    public String transferMoney(
            TransferRequestDto dto) {

        Account sender =
                accountRepository.findById(
                                dto.getFromAccountId())
                        .orElseThrow(() ->
                                new AccountNotFoundException(
                                        "Sender Not Found"));

        Account receiver =
                accountRepository.findById(
                                dto.getToAccountId())
                        .orElseThrow(() ->
                                new AccountNotFoundException(
                                        "Receiver Not Found"));

        if(sender.getStatus()
                == AccountStatus.BLOCKED) {

            throw new AccountBlockedException(
                    "Sender Account Blocked");
        }

        if(receiver.getStatus()
                == AccountStatus.BLOCKED) {

            throw new AccountBlockedException(
                    "Receiver Account Blocked");
        }

        if(sender.getBalance()
                < dto.getAmount()) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance");
        }

        sender.setBalance(
                sender.getBalance()
                        - dto.getAmount());

        receiver.setBalance(
                receiver.getBalance()
                        + dto.getAmount());

        accountRepository.save(sender);
        accountRepository.save(receiver);

        saveTransaction(
                sender,
                dto.getAmount(),
                TransactionType.TRANSFER,
                "Money Sent");

        saveTransaction(
                receiver,
                dto.getAmount(),
                TransactionType.TRANSFER,
                "Money Received");

        return "Transfer Successful";
    }

    // ----------------------------------------------------
    // BLOCK ACCOUNT
    // ----------------------------------------------------

    public String blockAccount(Long id) {

        Account account =
                accountRepository.findById(id)
                        .orElseThrow(() ->
                                new AccountNotFoundException(
                                        "Account Not Found"));

        account.setStatus(
                AccountStatus.BLOCKED);

        accountRepository.save(account);

        return "Account Blocked";
    }

    // ----------------------------------------------------
    // ACTIVATE ACCOUNT
    // ----------------------------------------------------

    public String activateAccount(Long id) {

        Account account =
                accountRepository.findById(id)
                        .orElseThrow(() ->
                                new AccountNotFoundException(
                                        "Account Not Found"));

        account.setStatus(
                AccountStatus.ACTIVE);

        accountRepository.save(account);

        return "Account Activated";
    }

    // ----------------------------------------------------
    // PRIVATE METHODS
    // ----------------------------------------------------

    private String generateAccountNumber() {

        Random random = new Random();

        return "ACC" +
                (100000 + random.nextInt(900000));
    }

    private void saveTransaction(
            Account account,
            Double amount,
            TransactionType type,
            String description) {

        Transaction transaction =
                new Transaction();

        transaction.setAccount(account);

        transaction.setAmount(amount);

        transaction.setTransactionType(type);

        transaction.setDescription(description);

        transaction.setTransactionDate(
                LocalDateTime.now());

        transactionRepository.save(transaction);
    }

    private AccountResponseDto mapToResponse(
            Account account) {

        return new AccountResponseDto(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountHolderName(),
                account.getBalance(),
                account.getStatus()
        );
    }
}