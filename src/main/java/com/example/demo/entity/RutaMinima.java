package com.example.demo.entity;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RutaMinima {
    private List<String> ruta;
    private Double costoTotal;
    private String mensaje;

    public RutaMinima(List<String> ruta, Double costoTotal, String mensaje) {
        this.ruta = ruta;
        this.costoTotal = costoTotal;
        this.mensaje = mensaje;
    }
}