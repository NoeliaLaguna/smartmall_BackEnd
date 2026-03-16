package com.smartmall.smartmall.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "dato_ambiental")
public class DatoAmbiental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double temperatura;
    private double humedad;
    private LocalDateTime fechaRegistro;

    public DatoAmbiental() {}

    public Long getId() { return id; }

    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) { this.temperatura = temperatura; }

    public double getHumedad() { return humedad; }
    public void setHumedad(double humedad) { this.humedad = humedad; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}