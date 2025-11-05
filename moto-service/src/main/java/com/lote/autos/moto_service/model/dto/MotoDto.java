package com.lote.autos.moto_service.model.dto;

import lombok.Builder;

import java.util.UUID;
@Builder
public class MotoDto {

    private UUID id;
    private String brand;
    private String model;
    private UUID userId;

    public MotoDto() {
    }

    public MotoDto(UUID id, String brand, String model, UUID userId) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.userId = userId;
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

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }
}
