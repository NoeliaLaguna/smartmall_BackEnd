package com.smartmall.smartmall.service;

import com.smartmall.smartmall.model.Restaurante;
import com.smartmall.smartmall.repository.RestauranteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestauranteService {

    private final RestauranteRepository restauranteRepository;

    public RestauranteService(RestauranteRepository restauranteRepository) {
        this.restauranteRepository = restauranteRepository;
    }

    public List<Restaurante> obtenerTodos() {
        return restauranteRepository.findAll();
    }

    public Restaurante obtenerPorId(Long id) {
        return restauranteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurante no encontrado"));
    }
}