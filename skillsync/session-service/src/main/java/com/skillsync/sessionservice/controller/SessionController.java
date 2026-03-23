package com.skillsync.sessionservice.controller;

import com.skillsync.sessionservice.dto.SessionRequestDTO;
import com.skillsync.sessionservice.dto.SessionResponseDTO;
import com.skillsync.sessionservice.service.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sessions")
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    @PostMapping
    public ResponseEntity<SessionResponseDTO> bookSession(@RequestBody SessionRequestDTO dto) {
        return ResponseEntity.ok(sessionService.bookSession(dto));
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<SessionResponseDTO> acceptSession(@PathVariable Long id) {
        return ResponseEntity.ok(sessionService.updateStatus(id, "ACCEPTED"));
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<SessionResponseDTO> rejectSession(@PathVariable Long id) {
        return ResponseEntity.ok(sessionService.updateStatus(id, "REJECTED"));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<SessionResponseDTO> cancelSession(@PathVariable Long id) {
        return ResponseEntity.ok(sessionService.updateStatus(id, "CANCELLED"));
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<SessionResponseDTO> completeSession(@PathVariable Long id) {
        return ResponseEntity.ok(sessionService.updateStatus(id, "COMPLETED"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SessionResponseDTO>> getSessionsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(sessionService.getSessionsByUser(userId));
    }
}
