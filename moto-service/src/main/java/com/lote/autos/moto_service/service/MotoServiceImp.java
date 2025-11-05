package com.lote.autos.moto_service.service;

import com.lote.autos.moto_service.entity.MotoEntity;
import com.lote.autos.moto_service.model.dto.MotoDto;
import com.lote.autos.moto_service.repository.MotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MotoServiceImp implements MotoService {

    @Autowired
    private MotoRepository motoRepository;

    @Override
    public List<MotoEntity> getAll() {

        return motoRepository.findAll();

    }

    @Override
    public MotoEntity getBikeById(UUID id) {
        return motoRepository.findById(id).orElse(null);
    }

    @Override
    public MotoEntity save(MotoEntity motoEntity) {
        return motoRepository.save(motoEntity);
    }

    @Override
    public void deleteMot(UUID id) {
        motoRepository.deleteById(id);
    }


    @Override
    public List<MotoEntity> findByUserId(UUID userId) {
        return motoRepository.findByUserId(userId);
    }


}
