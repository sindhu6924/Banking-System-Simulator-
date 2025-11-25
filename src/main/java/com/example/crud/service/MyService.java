package com.example.crud.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.crud.Exception.AccountNotFound;
import com.example.crud.Exception.CheckTheData;
import com.example.crud.Exception.InsufficientBalance;
import com.example.crud.Exception.InvalidAmountException;
import com.example.crud.Repository.AccountRepository;
import com.example.crud.Repository.TransactionRepository;
import com.example.crud.model.Account;
import com.example.crud.model.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class MyService {
	
	 private static final Logger logger = LoggerFactory.getLogger(MyService.class);
	
	@Autowired
	private AccountRepository repo;
	
	@Autowired
	private TransactionRepository transactionrepo;
	
	public Account create_account(Account data) {
		if (data.getHolderName() == null || data.getHolderName().trim().isEmpty()) {
	        throw new CheckTheData("Holder name cannot be empty!");
	    }
		String name = data.getHolderName().trim().toUpperCase();
		String initials = name.substring(0, Math.min(3, name.length()));
		int randomDigits = (int) (Math.random() * 9000) + 1000; 
		String accountNumber = initials + randomDigits;
		data.setAccountNumber(accountNumber);
		data.setBalance(0.0);
		data.setCreatedAt(new Date());
		data.setStatus("ACTIVE");
		return repo.save(data);	
	}
	
	public Account get_account(String AccountNumber) {
		Account a=repo.findById(AccountNumber).orElseThrow(()->new AccountNotFound("Account is not found"));
		return a;
	}
	
	public Account deposit(String AccountNumber,Double amount) {
		logger.info("Deposit request received for account: {}", AccountNumber);
		Account account=repo.findById(AccountNumber) .orElseThrow(() -> new AccountNotFound("Account not found"));
		if (amount <= 0) {
	        throw new InvalidAmountException("Deposit amount must be greater than zero");
	    }
	    account.setBalance(account.getBalance() + amount);
	    repo.save(account);
	    logger.info("Deposit successful. New balance: {}", account.getBalance());
	    saveTransaction(AccountNumber, "DEPOSIT", amount);
	    return account;
	}
	
	public Account withdraw(String AccountNumber,Double amount) {
		Account account=repo.findById(AccountNumber) .orElseThrow(() -> new AccountNotFound("Account not found"));
		if (amount == null || amount <= 0) {
			throw new InvalidAmountException("Withdrawal amount must be greater than zero");
		}
		if (account.getBalance() < amount) {
			throw new InsufficientBalance("Insufficient balance!");
		}
		account.setBalance(account.getBalance() - amount);
		repo.save(account);
		saveTransaction(AccountNumber, "WITHDRAW", amount);
		return account;
	}
	
	public String transfer(String fromAccount,String toAccount,Double amount)  {
	    if (amount == null || amount <= 0) {
	        throw new InvalidAmountException("Transfer amount must be greater than zero");
	    }
	    Account sender = repo.findById(fromAccount)
	            .orElseThrow(() -> new AccountNotFound("Sender account not found"));

	    Account receiver = repo.findById(toAccount)
	            .orElseThrow(() -> new AccountNotFound("Receiver account not found"));

	    if (sender.getBalance() < amount) {
	        throw new InsufficientBalance("Insufficient balance in sender's account!");
	    }
	    sender.setBalance(sender.getBalance() - amount);
	    receiver.setBalance(receiver.getBalance() + amount);
	    repo.save(sender);
	    repo.save(receiver);
	    saveTransaction(fromAccount, "TRANSFER_OUT", amount);
	    saveTransaction(toAccount, "TRANSFER_IN", amount);
	    return "Amount transferred successfully!";
	}
	
	public List<Transaction> getTransactions(String accountNumber) {
	    repo.findById(accountNumber)
	            .orElseThrow(() -> new AccountNotFound("Account not found"));
	    return transactionrepo.findByAccountNumber(accountNumber);
	}
	
	private void saveTransaction(String accountNumber, String type, Double amount) {
	    Transaction transaction = new Transaction();
	    transaction.setAccountNumber(accountNumber);
	    transaction.setType(type);
	    transaction.setAmount(amount);
	    transaction.setDate(new Date());
	    transactionrepo.save(transaction);
	}

}
