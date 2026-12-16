package com.roombookingmanagementsystem.auth.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.roombookingmanagementsystem.auth.dto.AuthResponse;
import com.roombookingmanagementsystem.user.dto.LoginRequest;
import com.roombookingmanagementsystem.user.dto.RegisterRequest;
import com.roombookingmanagementsystem.user.dto.UserResponse;
import com.roombookingmanagementsystem.user.service.UserService;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtService jwtService,
                       UserService userService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
    }

    public AuthResponse register(RegisterRequest request) {
        UserResponse user = userService.register(request);
        UserDetails principal = org.springframework.security.core.userdetails.User
                .withUsername(user.email())
                .password("")
                .authorities("ROLE_USER")
                .build();

        String token = jwtService.generateToken(principal);
        return new AuthResponse(token, "Bearer", jwtService.getExpirationMs(), user);
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email().trim().toLowerCase(),
                        request.password()
                )
        );

        UserDetails principal = (UserDetails) authentication.getPrincipal();
        UserResponse user = userService.getByEmail(principal.getUsername());
        String token = jwtService.generateToken(principal);

        return new AuthResponse(token, "Bearer", jwtService.getExpirationMs(), user);
    }
}
