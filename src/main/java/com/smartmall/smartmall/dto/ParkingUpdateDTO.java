package com.smartmall.smartmall.dto;

/**
 * DTO significa:
 * Data Transfer Object
 * Es una clase que se usa solo para transportar datos entre capas o entre sistemas.
 * La ESP32 envía datos → DTO
 * El Controller recibe esos datos → DTO
 * El Service los procesa → convierte a entidad
 */

public class ParkingUpdateDTO {

    private Long plazaId;
    private boolean ocupada;

    public ParkingUpdateDTO() {}

    public Long getPlazaId() {
        return plazaId;
    }

    public void setPlazaId(Long plazaId) {
        this.plazaId = plazaId;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }
}