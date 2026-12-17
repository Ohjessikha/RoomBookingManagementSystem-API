
package com.roombookingmanagementsystem.user.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.roombookingmanagementsystem.common.DuplicateEmailException;
import com.roombookingmanagementsystem.user.dto.RegisterRequest;
import com.roombookingmanagementsystem.user.model.Role;
import com.roombookingmanagementsystem.user.model.User;
import com.roombookingmanagementsystem.user.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    

    @Test
    void registerUserSuccessfully() {

        RegisterRequest request = new RegisterRequest(
                "Test User",
                "TEST@example.com",
                "Password@123"
        );

        when(userRepository.existsByEmailIgnoreCase("test@example.com"))
                .thenReturn(false);

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(passwordEncoder.encode("Password@123"))
        .thenReturn("encoded-password");
        var response = userService.register(request);

        assertNotNull(response);

        ArgumentCaptor<User> captor =
                ArgumentCaptor.forClass(User.class);

        verify(userRepository).save(captor.capture());

        User savedUser = captor.getValue();

        assertEquals("test@example.com", savedUser.getEmail());
        assertEquals("encoded-password", savedUser.getPassword());
        assertEquals(Role.USER, savedUser.getRole());

        verify(passwordEncoder).encode("Password@123");
    }

    @Test
    void registerDuplicateEmailShouldThrowException() {

        RegisterRequest request = new RegisterRequest(
                "Test User",
                "test@example.com",
                "Password@123"
        );

        when(userRepository.existsByEmailIgnoreCase("test@example.com"))
                .thenReturn(true);

        assertThrows(
                DuplicateEmailException.class,
                () -> userService.register(request)
        );

        verify(userRepository, never()).save(any(User.class));
    }
}
