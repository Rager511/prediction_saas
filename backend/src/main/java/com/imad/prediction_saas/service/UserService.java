package com.imad.prediction_saas.service;

import com.imad.prediction_saas.dto.UserRequest;
import com.imad.prediction_saas.dto.UserResponse;
import com.imad.prediction_saas.entity.User;
import com.imad.prediction_saas.exception.ResourceNotFoundException;
import com.imad.prediction_saas.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository repo) {
        this.repo = repo;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public List<UserResponse> getAllUsers() {
        return repo.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public UserResponse createUser(UserRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPasswordHash()));
        user.setRole(request.getRole() != null ? request.getRole() : User.Role.USER);
        return toDto(repo.save(user));
    }

    public UserResponse updateUser(Long id, UserRequest request) {
        User existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (request.getUsername() != null && !request.getUsername().isBlank()) {
            existing.setUsername(request.getUsername());
        }
        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            existing.setEmail(request.getEmail());
        }
        if (request.getPasswordHash() != null && !request.getPasswordHash().isBlank()) {
            existing.setPasswordHash(passwordEncoder.encode(request.getPasswordHash()));
        }
        if (request.getRole() != null) {
            existing.setRole(request.getRole());
        }

        return toDto(repo.save(existing));
    }

    public void deleteUser(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        repo.deleteById(id);
    }

    private UserResponse toDto(User user) {
        UserResponse dto = new UserResponse();
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setId(user.getId());
        return dto;
    }
}
