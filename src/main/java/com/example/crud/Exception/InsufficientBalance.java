package com.example.crud.Exception;

public class InsufficientBalance extends RuntimeException{
	public InsufficientBalance(String msg) {
		super(msg);
	}
}
