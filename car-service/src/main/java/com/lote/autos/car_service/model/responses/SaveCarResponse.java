package com.lote.autos.car_service.model.responses;

import com.lote.autos.car_service.model.CarDto;
import lombok.Builder;

@Builder
public class SaveCarResponse {
    private String message;
    private CarDto car;

    public SaveCarResponse() {
    }

    public SaveCarResponse(String message, CarDto car) {
        this.message = message;
        this.car = car;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public CarDto getCar() {
        return car;
    }

    public void setCar(CarDto car) {
        this.car = car;
    }
}
