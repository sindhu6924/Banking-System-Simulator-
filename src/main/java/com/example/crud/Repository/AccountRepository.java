package com.example.crud.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.crud.model.Account;

public interface AccountRepository extends MongoRepository<Account, String>{

}
