package com.lote.autos.user_service.model.responses;

import com.lote.autos.user_service.model.UserDto;
import lombok.Builder;

@Builder
public class GetUsersByIdResponse {
    private String message;
    private UserDto user;

    public GetUsersByIdResponse() {
    }
    public GetUsersByIdResponse(String message, UserDto user) {
        this.message = message;
        this.user = user;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }
}
