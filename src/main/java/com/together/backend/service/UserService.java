
package com.together.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;


import org.springframework.stereotype.Service;

import com.together.backend.dto.RegisterRequest;
import com.together.backend.dto.UserResponse;
import com.together.backend.dto.LoginRequest;
import com.together.backend.entity.User;
import com.together.backend.repository.UserRepository;
import com.together.backend.dto.AuthResponse;
import com.together.backend.service.JwtService;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.together.backend.dto.UpdateProfileRequest;

import com.together.backend.exception.ConflictException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;
    
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponse registerUser(RegisterRequest request) {
    	
        String email = request.getEmail().trim().toLowerCase();


        if (userRepository.existsByEmail(email)) {
            throw new ConflictException(
                "Email is already registered"
            );
        }
        
        User user = new User();
        
        user.setName(request.getName().trim());
        user.setEmail(email);

        // Hash the password before saving
        user.setPassword(
            passwordEncoder.encode(request.getPassword())
        );
        
        User savedUser = userRepository.save(user);

        return new UserResponse(
        		savedUser.getId(),
        		savedUser.getName(),
        		savedUser.getEmail(),
        		savedUser.getCreatedAt()
        		);
    }
    

public AuthResponse loginUser(LoginRequest request) {

    String email = request.getEmail().trim().toLowerCase();

    // Find user using email
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid email or password"
            ));

    // Verify entered password with stored BCrypt password
    boolean passwordMatches = passwordEncoder.matches(
            request.getPassword(),
            user.getPassword()
    );

    if (!passwordMatches) {
        throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid email or password"
        );
    }
    
    String token = jwtService.generateToken(user);
    
    

    // Return user details without password
    return new AuthResponse(
    		token,
            user.getId(),
            user.getName(),
            user.getEmail()
    );
}

public AuthResponse updateProfile(UpdateProfileRequest request) {

	Authentication authentication =
	        SecurityContextHolder.getContext().getAuthentication();

	if (authentication == null
	        || !authentication.isAuthenticated()
	        || !(authentication.getPrincipal() instanceof User)) {
	    throw new ResponseStatusException(
	            HttpStatus.UNAUTHORIZED,
	            "Please log in to continue"
	    );
	}

	User currentUser = (User) authentication.getPrincipal();

    String name = request.getName().trim();
    String email = request.getEmail().trim().toLowerCase();

    if (name.isEmpty() || email.isEmpty()) {
        throw new IllegalArgumentException("Name and email are required");
    }

    if (userRepository.existsByEmail(email)
            && !email.equalsIgnoreCase(currentUser.getEmail())) {
        throw new ConflictException("Email is already registered");
    }

    currentUser.setName(name);
    currentUser.setEmail(email);

    User savedUser = userRepository.save(currentUser);

    String newToken = jwtService.generateToken(savedUser);

    return new AuthResponse(
            newToken,
            savedUser.getId(),
            savedUser.getName(),
            savedUser.getEmail()
    );
}

}
