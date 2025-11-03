package com.nidhiya.chatstore.web.dto;

import javax.validation.constraints.NotNull;

public class FavoriteRequest {
    @NotNull
    public Boolean favorite;
}