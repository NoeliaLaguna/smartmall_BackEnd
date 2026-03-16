package com.smartmall.smartmall.service;

import com.smartmall.smartmall.dto.PeticionReservaDTO;
import com.smartmall.smartmall.model.Reserva;
import com.smartmall.smartmall.model.Restaurante;
import com.smartmall.smartmall.repository.ReservaRepository;
import com.smartmall.smartmall.repository.RestauranteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final RestauranteRepository restauranteRepository;

    public ReservaService(ReservaRepository reservaRepository,
            RestauranteRepository restauranteRepository) {
        this.reservaRepository = reservaRepository;
        this.restauranteRepository = restauranteRepository;
    }

    public Reserva crearReserva(PeticionReservaDTO dto) {

        Restaurante restaurante = restauranteRepository.findById(dto.getRestauranteId())
                .orElseThrow(() -> new RuntimeException("Restaurante no encontrado"));

        Reserva reserva = new Reserva();
        reserva.setNombreCliente(dto.getNombreCliente());
        reserva.setFecha(dto.getFecha());
        reserva.setNumeroPersonas(dto.getNumeroPersonas());
        reserva.setRestaurante(restaurante);

        return reservaRepository.save(reserva);
    }

    public List<Reserva> obtenerTodas() {
        return reservaRepository.findAll();
    }
}