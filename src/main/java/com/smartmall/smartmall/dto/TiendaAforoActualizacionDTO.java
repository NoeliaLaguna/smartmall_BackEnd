package com.smartmall.smartmall.dto;

public class TiendaAforoActualizacionDTO {

    private Long tiendaId;
    private int aforoActual;

    public TiendaAforoActualizacionDTO() {}

    public Long getTiendaId() {
        return tiendaId;
    }

    public void setTiendaId(Long tiendaId) {
        this.tiendaId = tiendaId;
    }

    public int getAforoActual() {
        return aforoActual;
    }

    public void setAforoActual(int aforoActual) {
        this.aforoActual = aforoActual;
    }
}