package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTOIn.CustomerDTOIn;
import com.example.project3.DTOIn.EmployeeDTOIn;
import com.example.project3.Model.Customer;
import com.example.project3.Model.Employee;
import com.example.project3.Model.User;
import com.example.project3.Repository.CustomerRepository;
import com.example.project3.Repository.EmployeeRepository;
import com.example.project3.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;


    public void registerEmployee(EmployeeDTOIn employeeDTO) {

        if (userRepository.findUserByUsername(employeeDTO.getUsername()) != null) {
            throw new ApiException("Username already exists");
        }
        if (userRepository.findUserByEmail(employeeDTO.getEmail()) != null) {
            throw new ApiException("Email already exists");
        }
        User user = new User();
        user.setUsername(employeeDTO.getUsername());
        user.setName(employeeDTO.getName());
        user.setEmail(employeeDTO.getEmail());
        user.setRole("EMPLOYEE");

        String hashedPassword = new BCryptPasswordEncoder().encode(employeeDTO.getPassword());
        user.setPassword(hashedPassword);

        Employee employee = new Employee();
        employee.setPosition(employeeDTO.getPosition());
        employee.setSalary(employeeDTO.getSalary());
        employee.setUser(user);


        user.setEmployee(employee);
        userRepository.save(user);
    }


    public void registerCustomer(CustomerDTOIn customerDTO) {

        if (userRepository.findUserByUsername(customerDTO.getUsername()) != null) {
            throw new ApiException("Username already exists");
        }

        if (userRepository.findUserByEmail(customerDTO.getEmail()) != null) {
            throw new ApiException("Email already exists");
        }

        User user = new User();
        user.setUsername(customerDTO.getUsername());
        user.setName(customerDTO.getName());
        user.setEmail(customerDTO.getEmail());
        user.setRole("CUSTOMER");

        String hashedPassword = new BCryptPasswordEncoder().encode(customerDTO.getPassword());
        user.setPassword(hashedPassword);

        Customer customer = new Customer();
        customer.setPhoneNumber(customerDTO.getPhoneNumber());
        customer.setUser(user);
        customer.setAccounts(new HashSet<>());


        user.setCustomer(customer);
        userRepository.save(user);
    }
}
