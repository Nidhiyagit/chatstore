package com.nidhiya.chatstore.web.dto;

import javax.validation.constraints.NotBlank;

public class RenameSessionRequest {
    @NotBlank
    public String title;
}