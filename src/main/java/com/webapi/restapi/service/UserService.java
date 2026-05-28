package com.webapi.restapi.service;

import com.webapi.restapi.dto.UserDTO;
import com.webapi.restapi.entity.User;
import com.webapi.restapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createUser(UserDTO dto) {
        User user = new User();
        user.setUsername(dto.username);
        user.setEmail(dto.email);
        user.setPassword(dto.password); // In real app, use BCryptPasswordEncoder
        user.setRole(dto.role);
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
