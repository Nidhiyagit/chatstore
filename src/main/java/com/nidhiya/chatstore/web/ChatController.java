package com.nidhiya.chatstore.web;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nidhiya.chatstore.domain.ChatMessage;
import com.nidhiya.chatstore.domain.ChatSession;
import com.nidhiya.chatstore.service.ChatService;
import com.nidhiya.chatstore.web.dto.CreateMessageRequest;
import com.nidhiya.chatstore.web.dto.CreateSessionRequest;
import com.nidhiya.chatstore.web.dto.FavoriteRequest;
import com.nidhiya.chatstore.web.dto.RenameSessionRequest;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
@Validated
public class ChatController {

    private final ChatService chatService;
    public ChatController(ChatService chatService) { this.chatService = chatService; }

    @PostMapping("/sessions")
    public ChatSession createSession(@Valid @RequestBody CreateSessionRequest req) {
        return chatService.createSession(req.userId, req.title);
    }

    @GetMapping("/sessions")
    public Page<ChatSession> listSessions(@RequestParam String userId, Pageable pageable) {
        return chatService.listSessions(userId, pageable);
    }

    @PatchMapping("/sessions/id/title")
    public ChatSession rename(@PathVariable Integer id, @RequestParam String userId, @Valid @RequestBody RenameSessionRequest req) {
        return chatService.renameSession(userId, id, req.title);
    }

    @PatchMapping("/sessions/id/favorite")
    public ChatSession favorite(@PathVariable Integer id, @RequestParam String userId, @Valid @RequestBody FavoriteRequest req) {
        return chatService.favoriteSession(userId, id, req.favorite.booleanValue());
    }

    @DeleteMapping("/sessions/id")
    public void delete(@PathVariable Integer id, @RequestParam String userId) {
        chatService.deleteSession(userId, id);
    }

    @PostMapping("/sessions/{id}/messages")
    public ChatMessage addMessage(@PathVariable Integer id, @RequestParam String userId, @Valid @RequestBody CreateMessageRequest req) {
        ChatMessage.Sender sender = ChatMessage.Sender.valueOf(req.sender.toUpperCase());
        return chatService.addMessage(userId, id, sender, req.content, req.context);
    }

    @GetMapping("/sessions/{id}/messages")
    public Page<ChatMessage> messages(@PathVariable Integer id, @RequestParam String userId, Pageable pageable) {
        return chatService.getMessages(userId, id, pageable);
    }
}
