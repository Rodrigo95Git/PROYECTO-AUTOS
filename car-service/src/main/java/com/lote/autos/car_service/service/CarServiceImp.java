package com.lote.autos.car_service.service;

import com.lote.autos.car_service.entity.CarEntity;
import com.lote.autos.car_service.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CarServiceImp implements CarService {

    @Autowired
    private CarRepository carRepository;

    @Override
    public List<CarEntity> getAll() {
        return carRepository.findAll();
    }

    @Override
    public CarEntity getCarById(UUID id) {
        return carRepository.findById(id).orElse(null);
    }

    @Override
    public CarEntity save(CarEntity car) {
        CarEntity carNew = carRepository.save(car);
        return carNew;
    }

    @Override
    public List<CarEntity> byUserId(UUID userId) {
        return carRepository.findByUserId(userId);
    }

    @Override
    public void deleteCar(UUID id) {
        carRepository.deleteById(id);
    }
}
