package com.example.auth_api.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.auth_api.entities.User;
import com.example.auth_api.repository.UserRepository;

@Service
public class OwnUserDetailsService implements UserDetailsService {

    private final UserRepository userRepo;

    @Autowired
    public OwnUserDetailsService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        if (!userRepo.existsByEmail(email)) {
            throw new UsernameNotFoundException("User Not Found with email: " + email);
        }

        User user = userRepo.findByEmail(email);

        return new org.springframework.security.core.userdetails.User(email, user.getPassword_hash(),
                Collections.emptyList());
    }
}
