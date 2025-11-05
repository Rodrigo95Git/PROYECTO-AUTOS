package com.lote.autos.moto_service.model.responses;

import com.lote.autos.moto_service.model.dto.MotoDto;
import lombok.Builder;

@Builder
public class SaveMotoResponse {
    private String message;
    private MotoDto moto;

    public SaveMotoResponse() {
    }

    public SaveMotoResponse(String message, MotoDto moto) {
        this.message = message;
        this.moto = moto;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public MotoDto getMoto() {
        return moto;
    }

    public void setMoto(MotoDto moto) {
        this.moto = moto;
    }
}
