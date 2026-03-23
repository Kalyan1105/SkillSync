package com.skillsync.sessionservice.repository;

import com.skillsync.sessionservice.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {
    List<Session> findByMentorIdOrLearnerId(Long mentorId, Long learnerId);
}
