package com.example.crud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import java.util.Date;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.crud.Exception.AccountNotFound;
import com.example.crud.Exception.InsufficientBalance;
import com.example.crud.Repository.AccountRepository;
import com.example.crud.Repository.TransactionRepository;
import com.example.crud.model.Account;
import com.example.crud.service.MyService;

public class TestFile {
	 @Mock
	 private AccountRepository accountRepo;

	 @Mock
	 private TransactionRepository transactionRepo;

	 @InjectMocks
	 private MyService service;
	 
	 @BeforeEach
	    void init() {
	        MockitoAnnotations.openMocks(this);
	    }
	
	@Test
	Account testCreateAccount() {
		Account account = new Account();
		account.setAccountNumber("SIN1234");
        account.setHolderName("Sindhu Test");
        account.setBalance(1000.0);
        account.setCreatedAt(new Date());
        account.setStatus("ACTIVE");
        return account;
	}
	  
	@Test
	void getAccount() {
		Account account = testCreateAccount();
        when(accountRepo.findById("SIN1234"))
                .thenReturn(Optional.of(account));
        Account result = service.get_account("SIN1234");
        assertEquals("SIN1234", result.getAccountNumber());
        assertEquals("Sindhu Test", result.getHolderName());
	}
	
	@Test
    void testGetAccountNotFound() {
        when(accountRepo.findById("INVALID"))
                .thenReturn(Optional.empty());
        assertThrows(AccountNotFound.class,
                () -> service.get_account("INVALID"));
    }
	 
	@Test
	Account testDeposit() {
	    Account account = new Account();
	    when(accountRepo.findById("SIN1234"))
        .thenReturn(Optional.of(account));
	    Account updated = service.deposit("SIN1234", 500.0);
	    assertEquals(1500.0, updated.getBalance());
	    return updated;
	}

	@Test
	void testWithdrawSuccess() {
		Account account = testCreateAccount();
		when(accountRepo.findById("SIN1234")).thenReturn(Optional.of(account));
		Account updated = service.withdraw("SIN1234", 300.0);
		assertEquals(700.0, updated.getBalance());
	}

	@Test
	void testWithdrawFailure() {
		Account account = testCreateAccount();
        when(accountRepo.findById("SIN1234"))
                .thenReturn(Optional.of(account));

        assertThrows(InsufficientBalance.class,
                () -> service.withdraw("SIN1234", 1500.0));
	}
	
	@Test
	void testTransferSuccess() {
	    Account sender = new Account();
	    sender.setAccountNumber("ACC1");
	    sender.setHolderName("Sender");
	    sender.setBalance(1000.0);
	    Account receiver = new Account();
	    receiver.setAccountNumber("ACC2");
	    receiver.setHolderName("Receiver");
	    receiver.setBalance(500.0);
	    when(accountRepo.findById("ACC1")).thenReturn(Optional.of(sender));
	    when(accountRepo.findById("ACC2")).thenReturn(Optional.of(receiver));
	    when(accountRepo.save(any())).thenReturn(sender);
	    String message = service.transfer("ACC1", "ACC2", 300.0);
	    assertEquals("Amount transferred successfully!", message);
	    assertEquals(700.0, sender.getBalance());
	    assertEquals(800.0, receiver.getBalance());
	}
	
	@Test
	void testTransferFails() {
	    Account sender = new Account();
	    sender.setAccountNumber("ACC1");
	    sender.setBalance(100.0);
	    Account receiver = new Account();
	    receiver.setAccountNumber("ACC2");
	    receiver.setBalance(500.0);
	    when(accountRepo.findById("ACC1")).thenReturn(Optional.of(sender));
	    when(accountRepo.findById("ACC2")).thenReturn(Optional.of(receiver));
	    assertThrows(InsufficientBalance.class,
	            () -> service.transfer("ACC1", "ACC2", 500.0));
	}

}
