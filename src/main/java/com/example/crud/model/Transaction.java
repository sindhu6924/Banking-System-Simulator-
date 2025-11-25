package com.example.crud.model;



import java.util.Date;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Getter;
import lombok.Setter;



@Getter
@Setter
@Document(collection = "transactions")
public class Transaction {
	@Id
	private String id;
	private String accountNumber;
    private String type;  
    private Double amount;
    private Date date;

}
