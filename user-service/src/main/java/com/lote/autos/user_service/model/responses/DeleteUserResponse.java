package com.lote.autos.user_service.model.responses;

import lombok.Builder;

@Builder
public class DeleteUserResponse {

    private String message;

    public DeleteUserResponse() {
    }

    public DeleteUserResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
