package com.lote.autos.user_service.model.responses;

import com.lote.autos.user_service.model.UserDto;
import lombok.Builder;

@Builder
public class SaveUserResponse {

    private String message;
    private UserDto user;

    public SaveUserResponse() {
    }

    public SaveUserResponse(String message, UserDto user) {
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
