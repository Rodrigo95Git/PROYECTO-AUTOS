package com.lote.autos.moto_service.model.responses;

import lombok.Builder;

@Builder
public class GetMotosByIdResponse {

    private String message;
    private GetMotoResponse moto;

    public GetMotosByIdResponse() {
    }

    public GetMotosByIdResponse(String message, GetMotoResponse moto) {
        this.message = message;
        this.moto = moto;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public GetMotoResponse getMoto() {
        return moto;
    }

    public void setMoto(GetMotoResponse moto) {
        this.moto = moto;
    }
}
