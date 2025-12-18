package com.example.project3.DTOIn;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AccountDTOIn {

    @NotEmpty(message = "Account number cannot be empty")
    @Pattern(regexp = "^\\d{4}-\\d{4}-\\d{4}$", message = "account number format should be like this: xxxx-xxxx-xxxx")
    private String accountNumber;


    @NotNull(message = "Balance cannot be null")
    @PositiveOrZero(message = "balance must be a non-negative")
    private Double balance;
}
