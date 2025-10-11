package com.example.panditji.auth.service;

import com.example.panditji.auth.dto.AuthResponse;
import com.example.panditji.auth.dto.UserDto;
import com.example.panditji.auth.model.User;
import com.example.panditji.auth.repo.UserRepository;
import com.example.panditji.exception.ResourceAlreadyExistsException;
import com.example.panditji.exception.UserNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserDto register(String username, String email, String rawPassword) {
        if (userRepository.existsByUsername(username))
            throw new ResourceAlreadyExistsException("username already exists");
        if (userRepository.existsByEmail(email)) throw new ResourceAlreadyExistsException("email already exists");
        String encoded = passwordEncoder.encode(rawPassword);
        User u = new User(username, email, encoded, "ROLE_USER");
        User saved = userRepository.save(u);
        return new UserDto(saved.getId(), saved.getUsername(), saved.getEmail(), saved.getRole());
    }



    public UserDto getByUsername(String username) {
        User u = userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException("user not found"));
        return new UserDto(u.getId(), u.getUsername(), u.getEmail(), u.getRole());
    }

    public User findEntityByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException("user not found"));
    }
}