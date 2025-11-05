package com.lote.autos.user_service.controller;

import com.lote.autos.user_service.entity.UserEntity;
import com.lote.autos.user_service.model.UserDto;
import com.lote.autos.user_service.model.feing.Car;
import com.lote.autos.user_service.model.feing.Moto;
import com.lote.autos.user_service.model.responses.DeleteUserResponse;
import com.lote.autos.user_service.model.responses.GetAllUsers;
import com.lote.autos.user_service.model.responses.GetUsersByIdResponse;
import com.lote.autos.user_service.model.responses.SaveUserResponse;
import com.lote.autos.user_service.service.UserService;
import jakarta.persistence.Table;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public ResponseEntity<GetAllUsers> getAll() {
        List<UserEntity> users = userService.getAll();
        if (users.isEmpty())
            return ResponseEntity.noContent().build();
        return new ResponseEntity<>(
                GetAllUsers.builder()
                        .message("Usuarios encontrados con exito")
                        .users(users.stream().map(user -> UserDto.builder()
                                .id(user.getId())
                                .name(user.getName())
                                .email(user.getEmail())
                                .build()).toList())
                        .build()
                , HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetUsersByIdResponse> getById(@PathVariable("id") UUID id) {
        UserEntity user = userService.getUserById(id);
        if (user == null)
            return ResponseEntity.notFound().build();
        return new ResponseEntity<>(
                GetUsersByIdResponse.builder()
                        .message("Usuario encontrado con exito")
                        .user(UserDto.builder()
                                .id(user.getId())
                                .name(user.getName())
                                .email(user.getEmail())
                                .build())
                        .build()
                , HttpStatus.OK
        );
    }

    @PostMapping()
    public ResponseEntity<SaveUserResponse> save(@RequestBody UserEntity user) {
        UserEntity userNew = userService.save(user);
        return new ResponseEntity<>(
                SaveUserResponse.builder()
                        .message("Usuario guardado con exito")
                        .user(UserDto.builder()
                                .id(userNew.getId())
                                .name(userNew.getName())
                                .email(user.getEmail())
                                .build())
                        .build()
                , HttpStatus.CREATED
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteUserResponse> delete(@PathVariable("id") UUID id) {
        userService.deleteUser(id);
        return new ResponseEntity<>(
                DeleteUserResponse.builder()
                        .message("Usuario eliminado con exito")
                        .build()
                , HttpStatus.OK
        );
    }

    //FEING CONFIGURATION

    @PostMapping("/savecar/{userId}")
    public ResponseEntity<Car> saveCar(@PathVariable("userId") UUID userId, @RequestBody Car car) {
        if (userService.getUserById(userId) == null)
            return ResponseEntity.notFound().build();
        Car carNew = userService.saveCar(userId, car);
        return ResponseEntity.ok(car);
    }

    @PostMapping("/saveMoto/{userId}")
    public ResponseEntity<Moto> saveMoto(@PathVariable("userId") UUID userId, @RequestBody Moto moto) {
        if (userService.getUserById(userId) == null)
            return ResponseEntity.notFound().build();
        Moto motoNew = userService.saveMoto(userId, moto);
        return ResponseEntity.ok(motoNew);
    }

    @GetMapping("/getAll/{userId}")
    public ResponseEntity<Map<String, Object>> getAllVehicles(@PathVariable("userId") UUID userId) {
        Map<String, Object> result = userService.getUserAndVehicles(userId);
        return ResponseEntity.ok(result);
    }


}
