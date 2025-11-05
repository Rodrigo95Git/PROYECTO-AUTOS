package com.lote.autos.moto_service.repository;

import com.lote.autos.moto_service.entity.MotoEntity;
import com.lote.autos.moto_service.model.dto.MotoDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MotoRepository extends JpaRepository<MotoEntity, UUID> {

    List<MotoEntity> findByUserId(UUID userId);

}
