package com.lote.autos.car_service.model.responses;

import lombok.Builder;

@Builder
public class DeleteCarResponse {
    private String message;

    public DeleteCarResponse() {
    }

    public DeleteCarResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
