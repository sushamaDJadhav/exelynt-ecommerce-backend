package com.exelynt.ecommerce.service;

import com.exelynt.ecommerce.dto.UserResponse;
import com.exelynt.ecommerce.entity.User;
import com.exelynt.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository; // ✅ FIX

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public UserResponse register(User user) {

        // ✅ Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // ✅ Save user
        User savedUser = userRepository.save(user);

        // ✅ Return DTO (no password)
        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole().name()
        );
    }
}