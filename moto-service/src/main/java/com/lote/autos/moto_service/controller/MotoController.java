package com.lote.autos.moto_service.controller;

import com.lote.autos.moto_service.entity.MotoEntity;
import com.lote.autos.moto_service.model.dto.MotoDto;
import com.lote.autos.moto_service.model.responses.*;
import com.lote.autos.moto_service.service.MotoService;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Builder
@RestController
@RequestMapping("/motos")
public class MotoController {
    @Autowired
    private MotoService motoService;

    @GetMapping
    public ResponseEntity<GetAllMotosResponse> getAll() {
        List<MotoEntity> motos = motoService.getAll();
        if (motos.isEmpty())
            return ResponseEntity.noContent().build();
        return new ResponseEntity<>(
                GetAllMotosResponse.builder()
                        .message("Motos encontradas correctamente")
                        .motos(motos.stream().map(moto -> GetMotoResponse.builder()
                                .id(moto.getId())
                                .brand(moto.getBrand())
                                .model(moto.getModel())
                                .build()).toList())
                        .build()
                , HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetMotosByIdResponse> getById(@PathVariable("id") UUID id) {
        MotoEntity moto = motoService.getBikeById(id);
        if (moto == null)
            return ResponseEntity.notFound().build();
        return new ResponseEntity<>(
                GetMotosByIdResponse.builder()
                        .message("Moto encontrada correctamente")
                        .moto(GetMotoResponse.builder()
                                .brand(moto.getBrand())
                                .model(moto.getModel())
                                .build())
                        .build()
                , HttpStatus.OK);

    }

    @PostMapping()
    public ResponseEntity<SaveMotoResponse> save(@RequestBody MotoEntity motoentity) {
        MotoEntity motoNew = motoService.save(motoentity);
        return new ResponseEntity<>(
                SaveMotoResponse.builder()
                        .message("Moto guardada correctamente")
                        .moto(MotoDto.builder()
                                .id(motoNew.getId())
                                .brand(motoNew.getBrand())
                                .model(motoNew.getModel())
                                .userId(motoNew.getUserId())
                                .build())
                        .build()
                , HttpStatus.CREATED

        );
    }

    @GetMapping("/byuser/{userId}")
    public ResponseEntity<GetAllMotosResponse> getByUserId(@PathVariable("userId") UUID userId) {
        List<MotoEntity> motos = motoService.findByUserId(userId);
        if (motos.isEmpty())
            return ResponseEntity.noContent().build();
        return new ResponseEntity<>(
                GetAllMotosResponse.builder()
                        .message("Motos del usuario encontradas correctamente")
                        .motos(motos.stream().map(moto -> GetMotoResponse.builder()
                                .id(moto.getId())
                                .brand(moto.getBrand())
                                .model(moto.getModel())
                                .build()).toList())
                        .build()
                , HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteMotoResponse> deleteMoto(@PathVariable("id") UUID id) {
        motoService.deleteMot(id);
        return new ResponseEntity<>(
                DeleteMotoResponse.builder()
                        .message("Moto eliminada correctamente")
                        .build()
                , HttpStatus.OK
        );
    }
}
