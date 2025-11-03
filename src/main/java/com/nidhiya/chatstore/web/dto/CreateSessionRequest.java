package com.nidhiya.chatstore.web.dto;

import javax.validation.constraints.NotBlank;

public class CreateSessionRequest {
    @NotBlank
    public String userId;
    @NotBlank
    public String title;
}