package com.smartjobportal.backend.service;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.smartjobportal.backend.security.JwtService;

import com.smartjobportal.backend.dto.LoginRequest;
import com.smartjobportal.backend.dto.RegisterRequest;
import com.smartjobportal.backend.entity.User;
import com.smartjobportal.backend.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtService jwtService;

    public User register(RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        return userRepository.save(user);
    }

    public String login(LoginRequest request) {

        Optional<User> user = userRepository.findByEmail(request.getEmail());

        if (user.isPresent() &&
                passwordEncoder.matches(request.getPassword(),
                        user.get().getPassword())) {

            return jwtService.generateToken(user.get().getEmail());
        }

        return "Invalid Email or Password";
    }

}