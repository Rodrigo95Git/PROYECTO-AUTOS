package com.lote.autos.Auth_service.service;

import com.lote.autos.Auth_service.authuserentity.AuthUserEntity;
import com.lote.autos.Auth_service.repository.AuthUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthUserService {
    @Autowired
    private AuthUserRepository authUserRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public String saveUser(AuthUserEntity authUserEntity) {
        authUserEntity.setPassword(passwordEncoder.encode(authUserEntity.getPassword()));
        authUserRepository.save(authUserEntity);
        return "User saved successfully";
    }

    public String generateToken(String username) {
        return jwtService.generateToken(username);
    }

    public void validateToken(String token) {
        jwtService.validateToken(token);
    }


}
