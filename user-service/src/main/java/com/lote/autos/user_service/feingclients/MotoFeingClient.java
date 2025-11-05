package com.lote.autos.user_service.feingclients;

import com.lote.autos.user_service.model.feing.Moto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "moto-service", url = "http://localhost:8003/motos")
public interface MotoFeingClient {

    @PostMapping
    Moto save(@RequestBody Moto moto);

    @GetMapping("/byuser/{userId}")
    List<Moto> getMotos(@PathVariable("userId") UUID userId);

}
