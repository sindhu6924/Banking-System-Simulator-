package com.example.crud.Repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.crud.model.Transaction;

public interface TransactionRepository extends MongoRepository<Transaction, String>{
	List<Transaction> findByAccountNumber(String accountNumber);
}
