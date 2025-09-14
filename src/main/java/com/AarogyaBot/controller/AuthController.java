package com.AarogyaBot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.AarogyaBot.model.JwtRequest;
import com.AarogyaBot.model.JwtResponse;
import com.AarogyaBot.model.User;
import com.AarogyaBot.repository.UserRepository;
import com.AarogyaBot.security.jwtutils.JwtHelper;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UserRepository userRepository; 

    @Autowired
    private JwtHelper jwtHelper;
    

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ Login API
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest request) {
        // Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Generate JWT
        String token = jwtHelper.generateJwtToken(authentication);

        // Build response
        JwtResponse response = new JwtResponse();
        response.setJwtToken(token);
        response.setEmail(request.getEmail());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // ✅ Registration API
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return new ResponseEntity<>("User already exists", HttpStatus.BAD_REQUEST);
        }
        // hash password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return new ResponseEntity<>("User registered successfully", HttpStatus.OK);
    }
}
