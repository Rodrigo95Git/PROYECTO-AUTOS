package com.lote.autos.user_service.feingclients;

import com.lote.autos.user_service.model.feing.Car;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "car-service", url = "http://localhost:8002/car")

public interface CarFeingClient {

    @PostMapping()
    Car save(@RequestBody Car car);

    @GetMapping("/byuser/{userId}")
    List<Car> getCars(@PathVariable("userId") UUID userId);
}
