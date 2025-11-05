package com.lote.autos.user_service.service;

import com.lote.autos.user_service.entity.UserEntity;
import com.lote.autos.user_service.model.feing.Car;
import com.lote.autos.user_service.model.feing.Moto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
@Service
public interface UserService {

    List<UserEntity> getAll();

    UserEntity getUserById(UUID id);

    UserEntity save(UserEntity user);

    void deleteUser(UUID id);

    Car saveCar(UUID userId, Car car);

    Moto saveMoto(UUID userId, Moto moto);

    Map<String, Object> getUserAndVehicles(UUID userId);
}
