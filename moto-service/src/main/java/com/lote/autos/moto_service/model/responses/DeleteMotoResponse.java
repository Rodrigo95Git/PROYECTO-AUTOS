package com.lote.autos.moto_service.model.responses;

import lombok.Builder;

@Builder
public class DeleteMotoResponse {

    private String message;

    public DeleteMotoResponse() {
    }


    public DeleteMotoResponse(String message) {

        this.message = message;
    }

    public String getMessage() {

        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
