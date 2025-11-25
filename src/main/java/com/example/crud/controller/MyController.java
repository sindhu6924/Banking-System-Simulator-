package com.example.crud.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.dto.TransferRequestDTO;
import com.example.crud.model.Account;
import com.example.crud.model.Transaction;
import com.example.crud.service.MyService;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/accounts")
public class MyController {
	
	 private static final Logger logger = LoggerFactory.getLogger(MyController.class);

	
	@Autowired
	private MyService service;
	
	@PostMapping
	public ResponseEntity<Account> post(@Valid @RequestBody Account data) {
		logger.info("Creating account for holder: {}", data.getHolderName());
		 Account account = service.create_account(data);
		 logger.info("Account created with account number: {}", account.getAccountNumber());
		 return new ResponseEntity<>(account, HttpStatus.CREATED);
	}
	
	@GetMapping("/{accountNumber}")
	public ResponseEntity<Account> get_account(@PathVariable String accountNumber) {
		logger.info("Fetching account details for accountNumber: {}", accountNumber);
		return ResponseEntity.ok(service.get_account(accountNumber));
	}
	
	@PutMapping("/{accountNumber}/deposit")
	public ResponseEntity<Account> deposit(@PathVariable String accountNumber,@RequestBody Account amount) {
		logger.info("Depositing amount {} to accountNumber: {}", amount.getBalance(), accountNumber);
        Account account = service.deposit(accountNumber, amount.getBalance());
        logger.info("New balance for accountNumber {}: {}", accountNumber, account.getBalance());
        return ResponseEntity.ok(account);
	}
	
	@PutMapping("/{accountNumber}/withdraw")
	public Account withdraw(@PathVariable String accountNumber,@RequestBody Account amount) {
		logger.info("Withdrawing amount {} from accountNumber: {}", amount.getBalance(), accountNumber);
        Account account = service.withdraw(accountNumber, amount.getBalance());
        logger.info("New balance for accountNumber {}: {}", accountNumber, account.getBalance());
        return account;
	}
	
	@PostMapping("/transfer")
	public ResponseEntity<String> transfer(@RequestBody TransferRequestDTO request) {
		logger.info("Transferring {} from {} to {}", request.getAmount(), request.getSourceAccount(), request.getDestinationAccount());
		String result= service.transfer(request.getSourceAccount(),request.getDestinationAccount(),request.getAmount());
		logger.info("Transfer result: {}", result);
		return ResponseEntity.ok(result);
	}
	
	@GetMapping("/{accountnumber}/transactions")
	public List<Transaction> transactions(@PathVariable String accountnumber) {
		return service.getTransactions(accountnumber);
	}
	
	
	
	
	

}
