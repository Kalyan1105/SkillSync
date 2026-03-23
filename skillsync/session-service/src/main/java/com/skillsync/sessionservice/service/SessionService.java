package com.skillsync.sessionservice.service;

import com.skillsync.sessionservice.dto.SessionRequestDTO;
import com.skillsync.sessionservice.dto.SessionResponseDTO;
import com.skillsync.sessionservice.dto.UserResponseDTO;
import com.skillsync.sessionservice.entity.Session;
import com.skillsync.sessionservice.feign.UserServiceClient;
import com.skillsync.sessionservice.repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final UserServiceClient userServiceClient;

    public SessionResponseDTO bookSession(SessionRequestDTO dto) {
        // Validate mentor via Feign
        UserResponseDTO mentor = userServiceClient.getUserById(dto.getMentorId());
        if (!mentor.getRole().equals("ROLE_MENTOR") || !mentor.getIsMentorApproved()) {
            throw new RuntimeException("Mentor not found or not approved: " + dto.getMentorId());
        }

        // Validate learner via Feign
        UserResponseDTO learner = userServiceClient.getUserById(dto.getLearnerId());
        if (learner == null) {
            throw new RuntimeException("Learner not found: " + dto.getLearnerId());
        }

        Session session = Session.builder()
                .mentorId(dto.getMentorId())
                .learnerId(dto.getLearnerId())
                .sessionDate(dto.getSessionDate())
                .status("REQUESTED")
                .build();

        // Optional: Log event
        System.out.println("[EVENT] SESSION_BOOKED: mentorId=" + dto.getMentorId() + ", learnerId=" + dto.getLearnerId());

        return toDTO(sessionRepository.save(session));
    }

    public SessionResponseDTO updateStatus(Long id, String status) {
        Session session = sessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session not found: " + id));
        session.setStatus(status);
        return toDTO(sessionRepository.save(session));
    }

    public List<SessionResponseDTO> getSessionsByUser(Long userId) {
        return sessionRepository.findByMentorIdOrLearnerId(userId, userId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    private SessionResponseDTO toDTO(Session session) {
        return SessionResponseDTO.builder()
                .sessionId(session.getSessionId())
                .mentorId(session.getMentorId())
                .learnerId(session.getLearnerId())
                .sessionDate(session.getSessionDate())
                .status(session.getStatus())
                .build();
    }
}
