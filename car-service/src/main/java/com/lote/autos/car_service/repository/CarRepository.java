package com.lote.autos.car_service.repository;

import com.lote.autos.car_service.entity.CarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CarRepository extends JpaRepository<CarEntity, UUID> {
    List<CarEntity> findByUserId(UUID userId);

}

