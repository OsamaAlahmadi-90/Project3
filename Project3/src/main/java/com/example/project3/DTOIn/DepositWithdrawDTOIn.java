package com.example.project3.DTOIn;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DepositWithdrawDTOIn {

    @NotNull(message = "account id cannot be null")
    private Integer account_id;


    @NotNull(message = "amount cannot be null")
    @Positive(message = "amount must be positive")
    private Double amount;
}
