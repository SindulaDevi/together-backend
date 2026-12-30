
package com.together.backend.controller;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.together.backend.dto.RegisterRequest;
import com.together.backend.dto.UserResponse;
import com.together.backend.service.UserService;
import com.together.backend.dto.AuthResponse;
import com.together.backend.dto.LoginRequest;

import jakarta.validation.Valid;

import com.together.backend.dto.UpdateProfileRequest;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(
            @Valid @RequestBody RegisterRequest request) {

        UserResponse response = userService.registerUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(
        @Valid @RequestBody LoginRequest request) {

    AuthResponse response = userService.loginUser(request);

    return ResponseEntity.ok(response);
 }
    
    @PutMapping("/me")
    public ResponseEntity<AuthResponse> updateProfile(
            @Valid @RequestBody UpdateProfileRequest request) {

        AuthResponse response = userService.updateProfile(request);

        return ResponseEntity.ok(response);
    }

}
