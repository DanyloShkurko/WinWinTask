package com.example.auth_api.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.auth_api.entities.User;
import com.example.auth_api.models.exception.UniqueConstraintException;
import com.example.auth_api.models.request.AuthRequest;
import com.example.auth_api.models.response.LoginResponse;
import com.example.auth_api.repository.UserRepository;
import com.example.auth_api.security.JwtUtil;
import com.example.auth_api.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtils;

    @Autowired
    public AuthServiceImpl(UserRepository userRepo, PasswordEncoder encoder,
            AuthenticationManager authenticationManager, JwtUtil jwtUtils) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
    }

    @Override
    public void register(AuthRequest request) {
        if (userRepo.existsByEmail(request.getEmail())) {
            throw new UniqueConstraintException("User with provided email: " + request.getEmail() + " already exists!");
        }

        final User newUser = new User();
        newUser.setEmail(request.getEmail());
        newUser.setPassword_hash(encoder.encode(request.getPassword()));
        userRepo.save(newUser);
    }

    @Override
    public LoginResponse login(AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        final UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        final LoginResponse loginResponse = new LoginResponse(jwtUtils.generateToken(userDetails.getUsername()),
                jwtUtils.getExp());
        
        return loginResponse;
    }

}
