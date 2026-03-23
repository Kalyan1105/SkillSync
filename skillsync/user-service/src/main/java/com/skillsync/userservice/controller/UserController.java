package com.skillsync.userservice.controller;

import com.skillsync.userservice.dto.UserResponseDTO;
import com.skillsync.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/mentors")
    public ResponseEntity<List<UserResponseDTO>> getMentors() {
        return ResponseEntity.ok(userService.getMentors());
    }

    @PutMapping("/mentors/{id}/approve")
    public ResponseEntity<UserResponseDTO> approveMentor(@PathVariable Long id) {
        return ResponseEntity.ok(userService.approveMentor(id));
    }
}
