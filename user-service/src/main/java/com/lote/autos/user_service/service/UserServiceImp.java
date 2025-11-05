package com.lote.autos.user_service.service;

import com.lote.autos.user_service.entity.UserEntity;
import com.lote.autos.user_service.feingclients.CarFeingClient;
import com.lote.autos.user_service.feingclients.MotoFeingClient;
import com.lote.autos.user_service.model.feing.Car;
import com.lote.autos.user_service.model.feing.Moto;
import com.lote.autos.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    CarFeingClient carFeingClient;

    @Autowired
    MotoFeingClient motoFeingClient;


    @Override
    public List<UserEntity> getAll() {
        return userRepository.findAll();
    }

    @Override
    public UserEntity getUserById(UUID id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public UserEntity save(UserEntity user) {
        UserEntity userNew = userRepository.save(user);
        return userNew;
    }

    @Override
    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }

    @Override
    public Car saveCar(UUID userId, Car car) {
        car.setUserId(userId);
        Car carNew = carFeingClient.save(car);
        return carNew;
    }

    @Override
    public Moto saveMoto(UUID userId, Moto moto) {
        moto.setUserId(userId);
        Moto motoNew = motoFeingClient.save(moto);
        return moto;
    }

    @Override
    public Map<String, Object> getUserAndVehicles(UUID userId) {

        Map<String, Object> result = new HashMap<>();

        UserEntity user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            result.put("Mensaje", "no existe el usuario");
            return result;
        }
        result.put("User", user);
        List<Car> cars = carFeingClient.getCars(userId);
        if (cars.isEmpty())
            result.put("Cars", "ese user no tiene coches");
        else
            result.put("Cars", cars);
        List<Moto> motos = motoFeingClient.getMotos(userId);
        if (motos.isEmpty())
            result.put("Motos", "ese user no tiene motos");
        else
            result.put("Motos", motos);
        return result;
    }


}
