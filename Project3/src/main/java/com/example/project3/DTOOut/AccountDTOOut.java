package com.example.project3.DTOOut;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AccountDTOOut {

    private Integer id;
    private String accountNumber;
    private Double balance;
    private Boolean isActive;
    private String customerName;

}