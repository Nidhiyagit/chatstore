package com.nidhiya.chatstore.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.nidhiya.chatstore.domain.ChatSession;

import java.util.Optional;

public interface ChatSessionRepository extends JpaRepository<ChatSession, String> {
    Page<ChatSession> findByUserIdAndDeletedAtIsNull(String userId, Pageable pageable);
    Optional<ChatSession> findByIdAndUserIdAndDeletedAtIsNull(Integer integer, String userId);
}
