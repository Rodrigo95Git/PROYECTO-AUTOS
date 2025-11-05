package com.lote.autos.car_service.service;

import com.lote.autos.car_service.entity.CarEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface CarService {

    List<CarEntity> getAll();

    CarEntity getCarById(UUID id);

    CarEntity save(CarEntity car);

    List<CarEntity> byUserId(UUID userId);

    void deleteCar(UUID id);
}
