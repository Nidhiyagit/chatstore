package com.nidhiya.chatstore.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nidhiya.chatstore.domain.ChatMessage;
import com.nidhiya.chatstore.domain.ChatSession;
import com.nidhiya.chatstore.repository.ChatMessageRepository;
import com.nidhiya.chatstore.repository.ChatSessionRepository;

import java.time.Instant;

@Service
@Transactional
public class ChatService {

    private final ChatSessionRepository sessionRepo;
    private final ChatMessageRepository messageRepo;

    public ChatService(ChatSessionRepository sessionRepo, ChatMessageRepository messageRepo) {
        this.sessionRepo = sessionRepo;
        this.messageRepo = messageRepo;
    }

    public ChatSession createSession(String userId, String title) {
        ChatSession s = new ChatSession();
        s.setUserId(userId);
        s.setTitle(title);
        return sessionRepo.save(s);
    }

    public ChatSession renameSession(String userId, Integer sessionId, String title) {
        ChatSession s = sessionRepo.findByIdAndUserIdAndDeletedAtIsNull(sessionId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found"));
        s.setTitle(title);
        s.setUpdatedAt(Instant.now());
        return sessionRepo.save(s);
    }

    public ChatSession favoriteSession(String userId, Integer sessionId, boolean favorite) {
        ChatSession s = sessionRepo.findByIdAndUserIdAndDeletedAtIsNull(sessionId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found"));
        s.setFavorite(favorite);
        s.setUpdatedAt(Instant.now());
        return sessionRepo.save(s);
    }

    public void deleteSession(String userId, Integer sessionId) {
        ChatSession s = sessionRepo.findByIdAndUserIdAndDeletedAtIsNull(sessionId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found"));
        s.setDeletedAt(Instant.now());
        s.setUpdatedAt(Instant.now());
        sessionRepo.save(s);
    }

    public Page<ChatSession> listSessions(String userId, Pageable pageable) {
        return sessionRepo.findByUserIdAndDeletedAtIsNull(userId, pageable);
    }

    public ChatMessage addMessage(String userId, Integer integer, ChatMessage.Sender sender, String content, String context) {
        ChatSession s = sessionRepo.findByIdAndUserIdAndDeletedAtIsNull(integer, userId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found"));
        ChatMessage m = new ChatMessage();
        m.setSession(s);
        m.setSender(sender);
        m.setContent(content);
        m.setContext(context);
        return messageRepo.save(m);
    }

    public Page<ChatMessage> getMessages(String userId, Integer sessionId, Pageable pageable) {
        ChatSession s = sessionRepo.findByIdAndUserIdAndDeletedAtIsNull(sessionId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found"));
        return messageRepo.findBySession(s, pageable);
    }
}
