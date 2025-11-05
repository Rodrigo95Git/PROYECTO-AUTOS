package com.lote.autos.user_service.model.feing;

import java.util.UUID;

public class Moto {

    private String brand;
    private String model;
    private UUID userId;

    public Moto() {
    }

    public Moto(String brand, String model, UUID userId) {
        this.brand = brand;
        this.model = model;
        this.userId = userId;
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
