package com.nidhiya.chatstore.web.dto;

import javax.validation.constraints.NotBlank;

public class CreateMessageRequest {
    @NotBlank
    public String sender; // USER / ASSISTANT / SYSTEM
    @NotBlank
    public String content;
    public String context;
}