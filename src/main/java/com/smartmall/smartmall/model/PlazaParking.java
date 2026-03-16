package com.smartmall.smartmall.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "plaza_parking")
public class PlazaParking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int numero;

    @Column(nullable = false)
    private boolean ocupada;

    private LocalDateTime ultimaActualizacion;

    public PlazaParking() {}

    public Long getId() { return id; }
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public boolean isOcupada() { return ocupada; }
    public void setOcupada(boolean ocupada) { this.ocupada = ocupada; }

    public LocalDateTime getUltimaActualizacion() { return ultimaActualizacion; }

    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) {
        this.ultimaActualizacion = ultimaActualizacion;
    }
}