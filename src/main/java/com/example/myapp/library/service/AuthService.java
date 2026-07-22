package com.example.myapp.library.service;

import com.example.myapp.library.model.User;
import com.example.myapp.library.repository.UserRepository;

import java.util.Optional;

public class AuthService {
    private final UserRepository userRepository = new UserRepository();

    public Optional<User> login(String username, String password) {
        return userRepository.login(username, password);
    }

    public boolean register(String username, String password, String fullName, String email, String phone) {
        return userRepository.register(username, password, fullName, email, phone);
    }
}
