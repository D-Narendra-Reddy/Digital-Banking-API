# Digital Banking API

A RESTful Banking Application built using Spring Boot, Spring Data JPA, Hibernate, and MySQL. This application allows users to create bank accounts, deposit money, withdraw money, transfer funds between accounts, manage account status, and view transaction history.

---

# 🚀 Features

### Account Management

* Create new bank account
* View account details
* View all accounts
* Activate account
* Block account

### Banking Operations

* Deposit money
* Withdraw money
* Transfer funds between accounts

### Transaction Management

* Maintain transaction history
* View all transactions
* View transactions by account

### Validation & Error Handling

* Request validation using Bean Validation
* Custom Exceptions
* Global Exception Handling
* Meaningful error responses

### Database

* MySQL Integration
* Spring Data JPA
* Hibernate ORM

### Architecture

* Layered Architecture
* DTO Pattern
* Service Layer
* Repository Layer
* REST APIs

---

# 🛠 Tech Stack

* Java 21
* Spring Boot 3
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Bean Validation
* Postman

---

# 📂 Project Structure

```text
src/main/java/com/nani/bankingapi

├── controller
│   ├── AccountController.java
│   └── TransactionController.java
│
├── dto
│   ├── AccountRequestDto.java
│   ├── AccountResponseDto.java
│   ├── TransferRequestDto.java
│   └── TransactionResponseDto.java
│
├── entity
│   ├── Account.java
│   └── Transaction.java
│
├── enums
│   ├── AccountStatus.java
│   └── TransactionType.java
│
├── exception
│   ├── AccountNotFoundException.java
│   ├── AccountBlockedException.java
│   ├── InsufficientBalanceException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java
│
├── repository
│   ├── AccountRepository.java
│   └── TransactionRepository.java
│
├── service
│   ├── AccountService.java
│   └── TransactionService.java
│
└── BankingApiApplication.java
```

---

# 🗄 Database Design

## Account Table

| Column              | Type      |
| ------------------- | --------- |
| id                  | BIGINT    |
| account_number      | VARCHAR   |
| account_holder_name | VARCHAR   |
| balance             | DOUBLE    |
| status              | VARCHAR   |
| created_at          | TIMESTAMP |

---

## Transaction Table

| Column           | Type      |
| ---------------- | --------- |
| id               | BIGINT    |
| amount           | DOUBLE    |
| transaction_type | VARCHAR   |
| description      | VARCHAR   |
| transaction_date | TIMESTAMP |
| account_id       | BIGINT    |

---

# 🔗 Entity Relationship

```text
Account (1)
    |
    |
    | One To Many
    |
    ↓
Transaction (Many)
```

One Account can have multiple Transactions.

---

# ⚙️ Setup Instructions

## Clone Repository

```bash
git clone https://github.com/yourusername/digital-banking-api.git
```

```bash
cd digital-banking-api
```

---

## Create Database

```sql
CREATE DATABASE banking_db;
```

---

## Configure application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking_db

spring.datasource.username=root

spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true

spring.jpa.properties.hibernate.format_sql=true
```

---

## Run Application

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

# 📌 API Endpoints

## Create Account

### Request

```http
POST /accounts
```

### Request Body

```json
{
  "accountHolderName": "Nani",
  "balance": 5000
}
```

### Response

```json
{
  "id": 1,
  "accountNumber": "ACC123456",
  "accountHolderName": "Nani",
  "balance": 5000,
  "status": "ACTIVE"
}
```

---

# Get All Accounts

```http
GET /accounts
```

---

# Get Account By ID

```http
GET /accounts/{id}
```

Example:

```http
GET /accounts/1
```

---

# Deposit Money

```http
PUT /accounts/{id}/deposit?amount=1000
```

Example:

```http
PUT /accounts/1/deposit?amount=1000
```

---

# Withdraw Money

```http
PUT /accounts/{id}/withdraw?amount=500
```

Example:

```http
PUT /accounts/1/withdraw?amount=500
```

---

# Transfer Money

```http
PUT /accounts/transfer
```

### Request Body

```json
{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 1000
}
```

### Response

```text
Transfer Successful
```

---

# Block Account

```http
PUT /accounts/{id}/block
```

Example:

```http
PUT /accounts/1/block
```

---

# Activate Account

```http
PUT /accounts/{id}/activate
```

Example:

```http
PUT /accounts/1/activate
```

---

# Get All Transactions

```http
GET /transactions
```

---

# Get Transactions By Account

```http
GET /transactions/account/{accountId}
```

Example:

```http
GET /transactions/account/1
```

---

# 🛡 Validation

Implemented using Jakarta Bean Validation.

Examples:

```java
@NotBlank
private String accountHolderName;
```

```java
@Positive
private Double amount;
```

```java
@PositiveOrZero
private Double balance;
```

---

# ❌ Custom Exceptions

The application uses custom exceptions for better error handling.

### AccountNotFoundException

Thrown when account is not found.

### InsufficientBalanceException

Thrown when withdrawal or transfer amount exceeds available balance.

### AccountBlockedException

Thrown when account status is BLOCKED.

---

# 🌍 Global Exception Handling

Implemented using:

```java
@ControllerAdvice
```

Provides consistent error responses.

Example:

```json
{
  "message": "Insufficient Balance",
  "status": 400,
  "timestamp": "2026-06-18T12:15:20"
}
```

---

# 🔄 Transaction Management

Fund transfer functionality uses:

```java
@Transactional
```

This ensures:

* Atomic Transactions
* Rollback on Failure
* Data Consistency

Example:

If money is deducted from sender account but receiver update fails, the entire transaction is rolled back automatically.

---

# 🎯 Key Concepts Demonstrated

* REST API Development
* Spring Boot
* Spring Data JPA
* Hibernate ORM
* MySQL Integration
* DTO Pattern
* Entity Relationships
* One-to-Many Mapping
* Many-to-One Mapping
* Validation
* Exception Handling
* Global Exception Handling
* Transaction Management
* Service Layer Architecture
* Repository Pattern

---

# 📈 Future Enhancements

* JWT Authentication
* Spring Security
* Account Statement Download
* Pagination and Sorting
* Swagger/OpenAPI Documentation
* Docker Containerization
* Email Notifications
* Role-Based Access Control
* Beneficiary Management
* Loan Management Module

---

# 👨‍💻 Author

**Narendra Reddy**

Java Backend Developer

Tech Stack:
Java | Spring Boot | Spring Data JPA | MySQL | REST APIs | Hibernate | Maven

---

### Resume Project Summary

**Digital Banking API**
Developed a production-style banking backend application using Spring Boot, Spring Data JPA, Hibernate, and MySQL. Implemented account management, deposits, withdrawals, fund transfers, transaction history tracking, DTO-based architecture, validation, custom exception handling, global exception handling, and transactional consistency using `@Transactional`. Designed JPA entity relationships and followed layered architecture principles for maintainability and scalability.
