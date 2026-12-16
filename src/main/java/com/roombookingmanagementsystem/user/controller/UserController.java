package com.roombookingmanagementsystem.user.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.roombookingmanagementsystem.user.dto.UserResponse;
import com.roombookingmanagementsystem.user.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public UserResponse getMyProfile(Authentication authentication) {
        return userService.getByEmail(authentication.getName());
    }
}
