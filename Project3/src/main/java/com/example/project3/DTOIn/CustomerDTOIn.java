package com.example.project3.DTOIn;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerDTOIn {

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

    @NotEmpty(message = "phone number cannot be empty")
    @Pattern(regexp = "^05\\d{8}$", message = "phone number must start with 05 and should be 10 digits")
    private String phoneNumber;
}
