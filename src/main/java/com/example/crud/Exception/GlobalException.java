package com.example.crud.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(CheckTheData.class)
	public ResponseEntity<String> handlecheckthedata(CheckTheData ex){
    	return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }
	
	@ExceptionHandler(InsufficientBalance.class)
	public ResponseEntity<String> handleinsufficientBalance(InsufficientBalance ex){
    	return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }
	
	@ExceptionHandler(InvalidAmountException.class)
	public ResponseEntity<String> handleInvalidAmount(InvalidAmountException ex){
    	return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }
	
	@ExceptionHandler(AccountNotFound.class)
	public ResponseEntity<String> handleAccountNotFound(AccountNotFound ex){
    	return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }

}
