package com.skillsync.userservice.service;

import com.skillsync.userservice.dto.*;
import com.skillsync.userservice.entity.User;
import com.skillsync.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponseDTO register(UserRequestDTO dto) {
        User user = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword()) // In production: encode password
                .role(dto.getRole() != null ? dto.getRole() : "ROLE_LEARNER")
                .skills(dto.getSkills())
                .experience(dto.getExperience())
                .isMentorApproved(false)
                .build();
        return toDTO(userRepository.save(user));
    }

    public UserResponseDTO login(LoginRequestDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + dto.getEmail()));
        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        return toDTO(user);
    }

    public UserResponseDTO getUserById(Long id) {
        return toDTO(userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id)));
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<UserResponseDTO> getMentors() {
        return userRepository.findByRole("ROLE_MENTOR").stream().map(this::toDTO).collect(Collectors.toList());
    }

    public UserResponseDTO approveMentor(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
        user.setIsMentorApproved(true);
        return toDTO(userRepository.save(user));
    }

    private UserResponseDTO toDTO(User user) {
        return UserResponseDTO.builder()
                .userId(user.getUserId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .skills(user.getSkills())
                .experience(user.getExperience())
                .isMentorApproved(user.getIsMentorApproved())
                .build();
    }
}
