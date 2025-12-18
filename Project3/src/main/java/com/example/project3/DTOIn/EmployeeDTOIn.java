package com.example.project3.DTOIn;

import jakarta.validation.constraints.*;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeDTOIn {



    @NotEmpty(message = "username cannot be empty")
    @Size(min = 4, max = 10, message = "username must be between 4 and 10 characters")
    private String username;

    @NotEmpty(message = "password cannot be empty")
    @Size(min = 6, message = "password must be at least 6 characters")
    private String password;

    @NotEmpty(message = "name cannot be empty")
    @Size(min = 2, max = 20, message = "name must be between 2 and 20 characters")
    private String name;

    @NotEmpty(message = "email cannot be empty")
    @Email(message = "email must be valid")
    private String email;

    @NotEmpty(message = "position cannot be empty")
    private String position;

    @NotNull(message = "salary cannot be null")
    @PositiveOrZero(message = "salary must be non-negative")
    private Double salary;
}