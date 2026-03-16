package com.smartmall.smartmall.controller;

import com.smartmall.smartmall.model.Restaurante;
import com.smartmall.smartmall.service.RestauranteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurantes")
@CrossOrigin
public class RestauranteController {

    private final RestauranteService restauranteService;

    public RestauranteController(RestauranteService restauranteService) {
        this.restauranteService = restauranteService;
    }

    @GetMapping
    public List<Restaurante> obtenerTodos() {
        return restauranteService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Restaurante obtenerPorId(@PathVariable Long id) {
        return restauranteService.obtenerPorId(id);
    }
}