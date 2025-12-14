package com.smarttravel.user.service;

import com.smarttravel.user.dto.UserResponse;
import com.smarttravel.user.entity.User;
import com.smarttravel.user.exception.UserNotFoundException;
import com.smarttravel.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getPhone());
    }

    public boolean existsById(Long id) {
        return userRepository.existsById(id);
    }
}

