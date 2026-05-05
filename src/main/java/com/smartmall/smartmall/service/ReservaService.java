package com.smartmall.smartmall.service;

import com.smartmall.smartmall.dto.PeticionReservaDTO;
import com.smartmall.smartmall.model.Reserva;
import com.smartmall.smartmall.model.Restaurante;
import com.smartmall.smartmall.repository.ReservaRepository;
import com.smartmall.smartmall.repository.RestauranteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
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


        if (dto.getFecha().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("No puedes hacer una reserva en el pasado");
        }


        if (dto.getFecha().isAfter(LocalDateTime.now().plusMonths(3))) {
            throw new RuntimeException("No puedes reservar con tanta antelación");
        }


        if (dto.getNumeroPersonas() <= 0) {
            throw new RuntimeException("Número de personas inválido");
        }


        boolean existe = reservaRepository.existsByNombreClienteAndFechaAndRestaurante(
                dto.getNombreCliente(),
                dto.getFecha(),
                restaurante
        );

        if (existe) {
            throw new RuntimeException("Ya existe una reserva con esos datos");
        }


        Reserva reserva = new Reserva();
        reserva.setNombreCliente(dto.getNombreCliente());
        reserva.setEmail(dto.getEmail());
        reserva.setFecha(dto.getFecha());
        reserva.setNumeroPersonas(dto.getNumeroPersonas());
        reserva.setRestaurante(restaurante);

        return reservaRepository.save(reserva);
    }

    public List<Reserva> obtenerTodas() {
        return reservaRepository.findAll();
    }
}