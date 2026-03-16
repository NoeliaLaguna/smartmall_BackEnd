package com.smartmall.smartmall.controller;

import com.smartmall.smartmall.model.Tienda;
import com.smartmall.smartmall.service.TiendaService;
import org.springframework.web.bind.annotation.*;
import com.smartmall.smartmall.dto.TiendaAforoActualizacionDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/tiendas")
@CrossOrigin
public class TiendaController {

    private final TiendaService tiendaService;

    public TiendaController(TiendaService tiendaService) {
        this.tiendaService = tiendaService;
    }

    @GetMapping
    public List<Tienda> obtenerTodas() {
        return tiendaService.obtenerTodasLasTiendas();
    }

    @GetMapping("/{id}")
    public Tienda obtenerPorId(@PathVariable Long id) {
        return tiendaService.obtenerTiendaPorId(id);
    }

    @PostMapping("/actualizar")
    public ResponseEntity<String> actualizarAforo(@RequestBody TiendaAforoActualizacionDTO dto) {

        tiendaService.actualizarAforo(dto);
        return ResponseEntity.ok("Aforo actualizado correctamente");
    }
}