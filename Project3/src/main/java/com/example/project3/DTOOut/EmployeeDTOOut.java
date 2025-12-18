package com.example.project3.DTOOut;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeDTOOut {
    private Integer id;
    private String username;
    private String name;
    private String email;
    private String position;
    private Double salary;
}