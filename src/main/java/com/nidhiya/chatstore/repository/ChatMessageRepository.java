package com.nidhiya.chatstore.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.nidhiya.chatstore.domain.ChatMessage;
import com.nidhiya.chatstore.domain.ChatSession;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, String> {
    Page<ChatMessage> findBySession(ChatSession session, Pageable pageable);
}
