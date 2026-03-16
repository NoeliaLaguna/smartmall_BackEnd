package com.smartmall.smartmall.dto;

import java.time.LocalDateTime;

public class PeticionReservaDTO {

    private Long restauranteId;
    private String nombreCliente;
    private LocalDateTime fecha;
    private int numeroPersonas;

    public PeticionReservaDTO() {}

    public Long getRestauranteId() { return restauranteId; }
    public void setRestauranteId(Long restauranteId) { this.restauranteId = restauranteId; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public int getNumeroPersonas() { return numeroPersonas; }
    public void setNumeroPersonas(int numeroPersonas) { this.numeroPersonas = numeroPersonas; }
}