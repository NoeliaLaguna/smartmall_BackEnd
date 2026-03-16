package com.smartmall.smartmall.service;

import com.smartmall.smartmall.model.Tienda;
import com.smartmall.smartmall.repository.TiendaRepository;
import org.springframework.stereotype.Service;
import com.smartmall.smartmall.dto.TiendaAforoActualizacionDTO;

import java.util.List;

@Service
public class TiendaService {

    private final TiendaRepository tiendaRepository;

    public TiendaService(TiendaRepository tiendaRepository) {
        this.tiendaRepository = tiendaRepository;
    }

    public List<Tienda> obtenerTodasLasTiendas() {
        return tiendaRepository.findAll();
    }

    public Tienda obtenerTiendaPorId(Long id) {
        return tiendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tienda no encontrada"));
    }

    public void actualizarAforo(TiendaAforoActualizacionDTO dto) {

        Tienda tienda = tiendaRepository.findById(dto.getTiendaId())
                .orElseThrow(() -> new RuntimeException("Tienda no encontrada"));

        if (dto.getAforoActual() < 0 || dto.getAforoActual() > tienda.getAforoMaximo()) {
            throw new RuntimeException("Aforo fuera de límites permitidos");
        }

        tienda.setAforoActual(dto.getAforoActual());
        tiendaRepository.save(tienda);
    }
}