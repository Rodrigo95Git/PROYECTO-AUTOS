package com.lote.autos.Auth_service.repository;

import com.lote.autos.Auth_service.authuserentity.AuthUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthUserRepository extends JpaRepository<AuthUserEntity, Long> {
     Optional<AuthUserEntity> findByUsername(String username);
}
