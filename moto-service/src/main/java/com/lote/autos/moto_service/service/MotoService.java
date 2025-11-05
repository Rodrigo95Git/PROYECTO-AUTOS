package com.lote.autos.moto_service.service;

import com.lote.autos.moto_service.entity.MotoEntity;
import com.lote.autos.moto_service.model.dto.MotoDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface MotoService {

    List<MotoEntity> getAll();

    MotoEntity getBikeById(UUID id);

    MotoEntity save(MotoEntity motoEntity);

    void deleteMot(UUID id);

    List<MotoEntity> findByUserId(UUID userId);
}
