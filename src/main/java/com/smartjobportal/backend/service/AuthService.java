package com.smartjobportal.backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartjobportal.backend.dto.LoginRequest;
import com.smartjobportal.backend.dto.RegisterRequest;
import com.smartjobportal.backend.entity.User;
import com.smartjobportal.backend.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User register(RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        return userRepository.save(user);
    }

    public String login(LoginRequest request) {

        Optional<User> user = userRepository.findByEmail(request.getEmail());

        if(user.isPresent() &&
           user.get().getPassword().equals(request.getPassword())) {

            return "Login Successful";
        }

        return "Invalid Email or Password";
    }

}