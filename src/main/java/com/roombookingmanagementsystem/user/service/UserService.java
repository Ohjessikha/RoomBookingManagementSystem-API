
package com.roombookingmanagementsystem.user.service;

import java.util.List;
import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.roombookingmanagementsystem.common.DuplicateEmailException;
import com.roombookingmanagementsystem.user.dto.RegisterRequest;
import com.roombookingmanagementsystem.user.dto.UserResponse;
import com.roombookingmanagementsystem.user.model.Role;
import com.roombookingmanagementsystem.user.model.User;
import com.roombookingmanagementsystem.user.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest request) {

        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(
                    "An account with this email already exists"
            );
        }

        User user = new User(
                request.name().trim(),
                email,
                passwordEncoder.encode(request.password()),
                Role.USER
        );

        return UserResponse.from(userRepository.save(user));
    }

    public UserResponse getByEmail(String email) {

        User user = userRepository.findByEmailIgnoreCase(
                email.trim()
        ).orElseThrow(() ->
                new IllegalArgumentException("User not found")
        );

        return UserResponse.from(user);
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserResponse::from)
                .toList();
    }
}
