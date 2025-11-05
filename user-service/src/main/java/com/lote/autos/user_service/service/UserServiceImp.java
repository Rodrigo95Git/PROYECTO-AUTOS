package com.lote.autos.user_service.service;

import com.lote.autos.user_service.entity.UserEntity;
import com.lote.autos.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    UserRepository userRepository;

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


}
