package com.lote.autos.car_service.model.responses;

import lombok.Builder;

@Builder
public class GetCarById {

    private String message;
    private GetCarResponse car;

    public GetCarById() {
    }

    public GetCarById(String message, GetCarResponse car) {
        this.message = message;
        this.car = car;
    }

    public GetCarResponse getCar() {
        return car;
    }

    public void setCar(GetCarResponse car) {
        this.car = car;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
