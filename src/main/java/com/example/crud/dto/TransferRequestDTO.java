package com.example.crud.dto;



import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TransferRequestDTO {
    private String sourceAccount;
    private String destinationAccount;
    private Double amount;
}


