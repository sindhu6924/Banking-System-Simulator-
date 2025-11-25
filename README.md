 Banking System Simulator 
 
1. Project Overview:

This is a Spring Boot monolithic application for managing a banking system. Users can create accounts, view account details, and transfer funds between accounts. The application uses MongoDB as the database for storing account information.

2. Features

Create, update, and view accounts.
Transfer money between accounts.
RESTful API end-points returning JSON responses.
Input validation and basic error handling.
Unit tests with 70%+ coverage.

3. Architecture Overview

Controller Layer  → handles API requests
Service Layer     → contains business logic
Repository Layer  → interacts with MongoDB
Model Layer       → defines data entities

Layers:
Controller → AccountController.java, TransferController.java
Service → AccountService.java, TransferService.java
Repository → AccountRepository.java
Model/DTO → Account.java,Transaction.java, TransferRequestDTO.java

4. Tech Stack

Java 17
Spring Boot 3.x
MongoDB
Maven
JUnit & Mockito (for testing)

5. Setup Instructions

1.Clone the repository

git clone https://github.com/sindhu6924/Banking-System-Simulator-.git
cd BankingSystemSimulator-MongoDB



6. API Documentation

1. Create a new account

Method: POST
Endpoint: /api/accounts
Request Body:
{
  "accountNumber": "123",
  "holderName": "Sindhu",
  "balance": 1000
}

Response Example:
{
  "accountNumber": "123",
  "holderName": "Sindhu",
  "balance": 1000
}


2. Get account details by account number

Method: GET
Endpoint: /api/accounts/{accountNumber}
Request Body: None
Response Example:
{
  "accountNumber": "123",
  "holderName": "Sindhu",
  "balance": 1000
}


3. Deposit money

Method: PUT
Endpoint: /api/accounts/{accountNumber}/deposit
Request Body:
{
  "balance": 500
}

Response Example:
{
  "accountNumber": "123",
  "holderName": "Sindhu",
  "balance": 1500
}


4. Withdraw money

Method: PUT
Endpoint: /api/accounts/{accountNumber}/withdraw

Request Body:
{
  "balance": 200
}

Response Example:
{
  "accountNumber": "123",
  "holderName": "Sindhu",
  "balance": 1300
}


5. Transfer money between accounts

Method: POST
Endpoint: /api/accounts/transfer

Request Body:
{
  "sourceAccount": "123",
  "destinationAccount": "456",
  "amount": 500
}

Response Example:
"Transfer successful"


6. Get transactions for an account

Method: GET
Endpoint: /api/accounts/{accountNumber}/transactions
Request Body: None

Response Example:

[
  { "type": "deposit", "amount": 500, "date": "2025-11-25T12:00:00" },
  { "type": "withdraw", "amount": 200, "date": "2025-11-25T12:30:00" }
]

7. Testing

Unit tests using JUnit 5 and Mockito
Core functionalities tested:

Creating accounts
Fetching accounts
Deposit & withdraw
Transfers
Exception handling (AccountNotFound, InsufficientBalance)

Example test class: TestFile.java
