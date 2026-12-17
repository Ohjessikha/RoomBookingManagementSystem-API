
package com.roombookingmanagementsystem.auth.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

import com.roombookingmanagementsystem.user.dto.LoginRequest;
import com.roombookingmanagementsystem.user.dto.UserResponse;
import com.roombookingmanagementsystem.user.model.Role;
import com.roombookingmanagementsystem.user.service.UserService;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @Mock
    private UserService userService;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private AuthService authService;

    @Test
    void loginSuccessfully() {

        LoginRequest request = new LoginRequest(
                "TEST@example.com",
                "Password@123"
        );

        UserDetails principal =
                org.springframework.security.core.userdetails.User
                        .withUsername("test@example.com")
                        .password("encoded-password")
                        .authorities("ROLE_USER")
                        .build();

        UserResponse user = new UserResponse(
                "user123",
                "Test User",
                "test@example.com",
                Role.USER,
                java.time.Instant.now()
        );

        when(authenticationManager.authenticate(any(
                UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);

        when(authentication.getPrincipal()).thenReturn(principal);
        when(userService.getByEmail("test@example.com")).thenReturn(user);
        when(jwtService.generateToken(principal)).thenReturn("test-jwt-token");
        when(jwtService.getExpirationMs()).thenReturn(86400000L);

        var response = authService.login(request);

        assertNotNull(response);
        assertEquals("test-jwt-token", response.token());
        assertEquals("Bearer", response.tokenType());
        assertEquals(user, response.user());

        verify(authenticationManager).authenticate(any(
                UsernamePasswordAuthenticationToken.class));
        verify(userService).getByEmail("test@example.com");
        verify(jwtService).generateToken(principal);
    }

    @Test
    void loginWithWrongPasswordShouldFail() {

        LoginRequest request = new LoginRequest(
                "test@example.com",
                "WrongPassword123"
        );

        when(authenticationManager.authenticate(any(
                UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new BadCredentialsException("Invalid credentials"));

        assertThrows(
                BadCredentialsException.class,
                () -> authService.login(request)
        );

        verify(userService, never()).getByEmail(anyString());
        verify(jwtService, never()).generateToken(any(UserDetails.class));
    }
}
