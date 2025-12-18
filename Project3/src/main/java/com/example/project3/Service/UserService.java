package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTOIn.UserDTOIn;
import com.example.project3.DTOOut.UserDTOOut;
import com.example.project3.Model.User;
import com.example.project3.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<UserDTOOut> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserDTOOut> userDTOOuts = new ArrayList<>();

        for (User u : users) {
            userDTOOuts.add(new UserDTOOut(u.getId(), u.getUsername(), u.getName(), u.getEmail(), u.getRole()));
        }

        return userDTOOuts;
    }


    public UserDTOOut getUserById(Integer userId) {
        User user = userRepository.findUserById(userId);

        if (user == null) {
            throw new ApiException("User with id: " + userId + " not found");
        }

        return new UserDTOOut(user.getId(), user.getUsername(), user.getName(), user.getEmail(), user.getRole());
    }

    public void updateUser(Integer userId, UserDTOIn userDTOIn) {
        User user = userRepository.findUserById(userId);

        if (user == null) {
            throw new ApiException("User with id: " + userId + " not found");
        }

        if (!user.getUsername().equals(userDTOIn.getUsername())) {
            User existingUser = userRepository.findUserByUsername(userDTOIn.getUsername());

            if (existingUser != null) {
                throw new ApiException("Username already exists");
            }

        }

        if (!user.getEmail().equals(userDTOIn.getEmail())) {
            User existingUser = userRepository.findUserByEmail(userDTOIn.getEmail());

            if (existingUser != null) {
                throw new ApiException("Email already exists");
            }
        }

        user.setUsername(userDTOIn.getUsername());
        user.setName(userDTOIn.getName());
        user.setEmail(userDTOIn.getEmail());
        user.setRole(userDTOIn.getRole());


        if (userDTOIn.getPassword() != null && !userDTOIn.getPassword().isEmpty()) {

            String hashedPassword = new BCryptPasswordEncoder().encode(userDTOIn.getPassword());

            user.setPassword(hashedPassword);
        }

        userRepository.save(user);
    }


    public void deleteUser(Integer userId) {
        User user = userRepository.findUserById(userId);
        if (user == null) {
            throw new ApiException("User with id: " + userId + " not found");
        }
        userRepository.delete(user);
    }
}