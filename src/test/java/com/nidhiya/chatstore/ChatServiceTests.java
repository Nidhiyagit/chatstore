package com.nidhiya.chatstore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.nidhiya.chatstore.domain.ChatMessage;
import com.nidhiya.chatstore.domain.ChatSession;
import com.nidhiya.chatstore.service.ChatService;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class ChatServiceTests {

    @Autowired
    ChatService chatService;

    @Test
    void endToEnd() {
        ChatSession s = chatService.createSession("u1","hello");
        assertThat(s.getId()).isNotNull();
        chatService.addMessage("u1", s.getId(), ChatMessage.Sender.USER, "Hi", null);
        assertThat(chatService.getMessages("u1", s.getId(), org.springframework.data.domain.PageRequest.of(0,10)).getTotalElements()).isEqualTo(1L);
    }
}
