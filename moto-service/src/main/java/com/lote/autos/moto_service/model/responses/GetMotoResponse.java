package com.lote.autos.moto_service.model.responses;

import lombok.Builder;

import java.util.UUID;

@Builder
public class GetMotoResponse {
    private UUID id;
    private String brand;
    private String model;

    public GetMotoResponse() {
    }

    public GetMotoResponse(UUID id, String brand, String model) {
        this.id = id;
        this.brand = brand;
        this.model = model;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
