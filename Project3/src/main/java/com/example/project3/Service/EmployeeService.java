package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTOOut.EmployeeDTOOut;
import com.example.project3.Model.Employee;
import com.example.project3.Model.User;
import com.example.project3.Repository.EmployeeRepository;
import com.example.project3.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;


    public List<EmployeeDTOOut> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeDTOOut> employeeDTOOuts = new ArrayList<>();

        for (Employee e : employees) {
            User user = e.getUser();
            employeeDTOOuts.add(new EmployeeDTOOut(e.getId(), user.getUsername(), user.getName(), user.getEmail(), e.getPosition(), e.getSalary()));
        }

        return employeeDTOOuts;
    }


    public void updateEmployee(Integer employeeId, String position, Double salary) {
        Employee employee = employeeRepository.findEmployeeById(employeeId);

        if (employee == null) {
            throw new ApiException("Employee with id: " + employeeId + " not found");
        }

        employee.setPosition(position);
        employee.setSalary(salary);

        employeeRepository.save(employee);
    }


    public void deleteEmployee(Integer employeeId) {
        Employee employee = employeeRepository.findEmployeeById(employeeId);

        if (employee == null) {
            throw new ApiException("Employee with id: " + employeeId + " not found");
        }

        User user = employee.getUser();
        userRepository.delete(user);
    }

    public EmployeeDTOOut getEmployeeById(Integer employeeId) {
        Employee employee = employeeRepository.findEmployeeById(employeeId);

        if (employee == null) {
            throw new ApiException("Employee with id: " + employeeId + " not found");
        }

        User user = employee.getUser();

        return new EmployeeDTOOut(employee.getId(), user.getUsername(), user.getName(), user.getEmail(), employee.getPosition(), employee.getSalary());
    }
}