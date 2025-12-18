package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTOOut.CustomerDTOOut;
import com.example.project3.Model.Customer;
import com.example.project3.Model.User;
import com.example.project3.Repository.CustomerRepository;
import com.example.project3.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    public List<CustomerDTOOut> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        List<CustomerDTOOut> customerDTOOuts = new ArrayList<>();

        for (Customer c : customers) {
            User user = c.getUser();
            int accountCount = c.getAccounts().size();
            customerDTOOuts.add(new CustomerDTOOut(c.getId(), user.getUsername(), user.getName(), user.getEmail(), c.getPhoneNumber(), accountCount));
        }

        return customerDTOOuts;
    }


    public void updateCustomer(Integer customerId, String phoneNumber) {
        Customer customer = customerRepository.findCustomerById(customerId);

        if (customer == null) {
            throw new ApiException("Customer with id: " + customerId + " not found");
        }

        customer.setPhoneNumber(phoneNumber);
        customerRepository.save(customer);
    }


    public void deleteCustomer(Integer customerId) {
        Customer customer = customerRepository.findCustomerById(customerId);

        if (customer == null) {
            throw new ApiException("Customer with id: " + customerId + " not found");
        }

        User user = customer.getUser();
        userRepository.delete(user);
    }

    public CustomerDTOOut getCustomerById(Integer customerId) {
        Customer customer = customerRepository.findCustomerById(customerId);

        if (customer == null) {
            throw new ApiException("Customer with id: " + customerId + " not found");
        }

        User user = customer.getUser();
        int accountCount = customer.getAccounts().size();

        return new CustomerDTOOut(customer.getId(), user.getUsername(), user.getName(), user.getEmail(), customer.getPhoneNumber(), accountCount);
    }
}
