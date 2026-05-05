package com.smartmall.smartmall.controller;

import com.smartmall.smartmall.dto.PeticionReservaDTO;
import com.smartmall.smartmall.model.Reserva;
import com.smartmall.smartmall.service.ReservaService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@CrossOrigin
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    public Reserva crearReserva(@Valid @RequestBody PeticionReservaDTO dto) {
        return reservaService.crearReserva(dto);
    }

    @GetMapping
    public List<Reserva> obtenerTodas() {
        return reservaService.obtenerTodas();
    }
}