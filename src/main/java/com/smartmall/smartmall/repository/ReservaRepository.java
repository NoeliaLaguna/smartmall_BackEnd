package com.smartmall.smartmall.repository;

import com.smartmall.smartmall.model.Reserva;
import com.smartmall.smartmall.model.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByRestauranteId(Long restauranteId);

    boolean existsByNombreClienteAndFechaAndRestaurante(
            String nombreCliente,
            LocalDateTime fecha,
            Restaurante restaurante
    );

}