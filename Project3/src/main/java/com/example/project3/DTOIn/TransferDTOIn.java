package com.example.project3.DTOIn;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TransferDTOIn {

    @NotNull(message = "from account id cannot be null")
    private Integer from_account_id;

    @NotNull(message = "to account id cannot be null")
    private Integer to_account_id;


    @NotNull(message = "amount cannot be null")
    @Positive(message = "amount must be positive")
    private Double amount;
}