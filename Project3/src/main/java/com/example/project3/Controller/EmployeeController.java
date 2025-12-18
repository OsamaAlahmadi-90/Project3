package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.DTOOut.EmployeeDTOOut;
import com.example.project3.Service.EmployeeService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllEmployees() {
        return ResponseEntity.status(200).body(employeeService.getAllEmployees());
    }

    @GetMapping("/get/{employeeId}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Integer employeeId) {
        return ResponseEntity.status(200).body(employeeService.getEmployeeById(employeeId));
    }

    @PutMapping("/update/{employeeId}")
    public ResponseEntity<?> updateEmployee(@PathVariable Integer employeeId, @RequestParam @NotEmpty String position, @RequestParam @NotNull @PositiveOrZero Double salary) {
        employeeService.updateEmployee(employeeId, position, salary);
        return ResponseEntity.status(200).body(new ApiResponse("Employee has been updated"));
    }

    @DeleteMapping("/delete/{employeeId}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Integer employeeId) {
        employeeService.deleteEmployee(employeeId);
        return ResponseEntity.status(200).body(new ApiResponse("Employee has been deleted"));
    }

}
