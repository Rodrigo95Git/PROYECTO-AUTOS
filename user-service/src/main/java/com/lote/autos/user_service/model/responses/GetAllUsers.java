package com.lote.autos.user_service.model.responses;

import com.lote.autos.user_service.model.UserDto;
import lombok.Builder;

import java.util.List;

@Builder
public class GetAllUsers {

    private String message;
    private List<UserDto> users;

    public GetAllUsers() {
    }

    public GetAllUsers(String message, List<UserDto> users) {
        this.message = message;
        this.users = users;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<UserDto> getUsers() {
        return users;
    }

    public void setUsers(List<UserDto> users) {
        this.users = users;
    }
}
