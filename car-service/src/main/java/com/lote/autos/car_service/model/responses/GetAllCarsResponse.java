package com.lote.autos.car_service.model.responses;

import lombok.Builder;

import java.util.List;

@Builder
public class GetAllCarsResponse {

    private String message;
    private List<GetCarResponse> cars;

    public GetAllCarsResponse() {
    }

    public GetAllCarsResponse(String message, List<GetCarResponse> cars) {
        this.message = message;
        this.cars = cars;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<GetCarResponse> getCars() {
        return cars;
    }

    public void setCars(List<GetCarResponse> cars) {
        this.cars = cars;
    }
}
