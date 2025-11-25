package com.example.crud.model;

import java.util.Date;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Document(collection = "Account_Details")
public class Account {
	@Id
	@Field("_id")
	private String accountNumber;
	@NotBlank(message = "Holder name is required")
	@Field("holderName")
	private String holderName;
	 @Field("balance")
	private Double balance;
	 @Field("status")
	private String status;
	 @Field("createdAt")
	private Date createdAt;

	private List<String> transactionIds;
}
