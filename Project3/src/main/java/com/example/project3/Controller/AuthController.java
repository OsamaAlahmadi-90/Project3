package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.DTOIn.CustomerDTOIn;
import com.example.project3.DTOIn.EmployeeDTOIn;
import com.example.project3.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register/customer")
    public ResponseEntity<?> registerCustomer(@Valid @RequestBody CustomerDTOIn customerDTOIn) {
        authService.registerCustomer(customerDTOIn);
        return ResponseEntity.status(200).body(new ApiResponse("Customer has been registered username: " + customerDTOIn.getUsername()));
    }

    @PostMapping("/register/employee")
    public ResponseEntity<?> registerEmployee(@Valid @RequestBody EmployeeDTOIn employeeDTOIn) {
        authService.registerEmployee(employeeDTOIn);
        return ResponseEntity.status(200).body(new ApiResponse("Employee has been registered with username: " + employeeDTOIn.getUsername()));
    }
}
