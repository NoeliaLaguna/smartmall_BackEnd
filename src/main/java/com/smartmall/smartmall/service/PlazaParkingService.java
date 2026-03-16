package com.smartmall.smartmall.service;

import com.smartmall.smartmall.model.PlazaParking;
import com.smartmall.smartmall.repository.PlazaParkingRepository;
import org.springframework.stereotype.Service;
import com.smartmall.smartmall.dto.ParkingUpdateDTO;
import java.time.LocalDateTime;

import java.util.List;

@Service
public class PlazaParkingService {

    private final PlazaParkingRepository plazaParkingRepository;

    public PlazaParkingService(PlazaParkingRepository plazaParkingRepository) {
        this.plazaParkingRepository = plazaParkingRepository;
    }

    public List<PlazaParking> obtenerTodasLasPlazas() {
        return plazaParkingRepository.findAll();
    }

    public List<PlazaParking> obtenerPlazasLibres() {
        return plazaParkingRepository.findByOcupadaFalse();
    }

    public void actualizarEstadoPlaza(ParkingUpdateDTO dto) {

        PlazaParking plaza = plazaParkingRepository.findById(dto.getPlazaId())
                .orElseThrow(() -> new RuntimeException("Plaza no encontrada"));

        plaza.setOcupada(dto.isOcupada());
        plaza.setUltimaActualizacion(LocalDateTime.now());

        plazaParkingRepository.save(plaza);
    }
}