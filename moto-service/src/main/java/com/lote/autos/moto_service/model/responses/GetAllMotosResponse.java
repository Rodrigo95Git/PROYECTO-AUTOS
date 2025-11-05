package com.lote.autos.moto_service.model.responses;

import lombok.Builder;

import java.util.List;

@Builder
public class GetAllMotosResponse {
    private String message;
    private List<GetMotoResponse> motos;

    public GetAllMotosResponse() {
    }

    public GetAllMotosResponse(String message, List<GetMotoResponse> motos) {
        this.message = message;
        this.motos = motos;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<GetMotoResponse> getMotos() {
        return motos;
    }

    public void setMotos(List<GetMotoResponse> motos) {
        this.motos = motos;
    }
}
