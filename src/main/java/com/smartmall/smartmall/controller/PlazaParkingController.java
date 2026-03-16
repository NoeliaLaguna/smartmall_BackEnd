package com.smartmall.smartmall.controller;

import com.smartmall.smartmall.model.PlazaParking;
import com.smartmall.smartmall.service.PlazaParkingService;
import org.springframework.web.bind.annotation.*;
import com.smartmall.smartmall.dto.ParkingUpdateDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
@CrossOrigin
public class PlazaParkingController {

    private final PlazaParkingService plazaParkingService;

    public PlazaParkingController(PlazaParkingService plazaParkingService) {
        this.plazaParkingService = plazaParkingService;
    }

    @GetMapping
    public List<PlazaParking> obtenerTodasLasPlazas() {
        return plazaParkingService.obtenerTodasLasPlazas();
    }

    @GetMapping("/libres")
    public List<PlazaParking> obtenerPlazasLibres() {
        return plazaParkingService.obtenerPlazasLibres();
    }

    @PostMapping("/update")
    public ResponseEntity<String> actualizarPlaza(@RequestBody ParkingUpdateDTO dto) {

        plazaParkingService.actualizarEstadoPlaza(dto);
        return ResponseEntity.ok("Plaza actualizada correctamente");
    }

}