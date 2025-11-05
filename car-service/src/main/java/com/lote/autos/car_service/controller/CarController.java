package com.lote.autos.car_service.controller;

import com.lote.autos.car_service.entity.CarEntity;
import com.lote.autos.car_service.model.CarDto;
import com.lote.autos.car_service.model.responses.*;
import com.lote.autos.car_service.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/car")
public class CarController {

    @Autowired
    private CarService carService;

    @GetMapping
    public ResponseEntity<GetAllCarsResponse> getAll() {
        List<CarEntity> cars = carService.getAll();
        if (cars.isEmpty())
            return ResponseEntity.noContent().build();
        return new ResponseEntity<>(
                GetAllCarsResponse.builder()
                        .message("Carros encontrados correctamente")
                        .cars(cars.stream().map(car -> GetCarResponse.builder()
                                .id(car.getId())
                                .brand(car.getBrand())
                                .model(car.getModel())
                                .build()).toList())
                        .build()
                , HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetCarById> getById(@PathVariable("id") UUID id) {
        CarEntity car = carService.getCarById(id);
        if (car == null)
            return ResponseEntity.notFound().build();
        return new ResponseEntity<>(
                GetCarById.builder()
                        .message("Carro encontrado correctamente")
                        .car(GetCarResponse.builder()
                                .id(car.getId())
                                .brand(car.getBrand())
                                .model(car.getModel())
                                .build())

                        .build()
                , HttpStatus.OK
        );
    }

    @PostMapping()
    public ResponseEntity<SaveCarResponse> save(@RequestBody CarEntity car) {
        CarEntity carNew = carService.save(car);
        return new ResponseEntity<>(
                SaveCarResponse.builder()
                        .message("Carro guardado correctamente")
                        .car(CarDto.builder()
                                .id(carNew.getId())
                                .brand(carNew.getBrand())
                                .model(carNew.getModel())
                                .userId(carNew.getUserId())
                                .build())
                        .build()
                , HttpStatus.CREATED

        );
    }

    @GetMapping("/byuser/{userId}")
    public ResponseEntity<GetAllCarsResponse> getByUserId(@PathVariable("userId") UUID userId) {
        List<CarEntity> cars = carService.byUserId(userId);
        if (cars.isEmpty())
            return ResponseEntity.noContent().build();
        return new ResponseEntity<>(
                GetAllCarsResponse.builder()
                        .message("Carros encontrados correctamente")
                        .cars(cars.stream().map(car -> GetCarResponse.builder()
                                .id(car.getId())
                                .brand(car.getBrand())
                                .model(car.getModel())
                                .build()).toList())
                        .build()
                , HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteCarResponse> deleteCar(@PathVariable("id") UUID id) {
        carService.deleteCar(id);
        return new ResponseEntity<>(
                DeleteCarResponse.builder()
                        .message("Carro eliminado correctamente")
                        .build()
                , HttpStatus.OK
        );
    }
}
