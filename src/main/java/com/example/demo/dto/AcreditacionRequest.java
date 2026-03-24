package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AcreditacionRequest {

    private Long idPuntoVenta;
    private BigDecimal importe;
    private String nombrePuntoDeVenta;
    private LocalDateTime fechaDeRecepcion; 

public AcreditacionRequest(Long idPuntoVenta, BigDecimal importe, java.time.LocalDateTime fechaDeRecepcion, String nombrePuntoDeVenta) {
    this.idPuntoVenta = idPuntoVenta;
    this.importe = importe;
    this.fechaDeRecepcion = fechaDeRecepcion;
    this.nombrePuntoDeVenta = nombrePuntoDeVenta;
}

public Long getIdPuntoVenta() {
    return idPuntoVenta;
}

public void setIdPuntoVenta(Long idPuntoVenta) {
    this.idPuntoVenta = idPuntoVenta;
}

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public String getNombrePuntoDeVenta() {
        return nombrePuntoDeVenta;
    }

    public void setNombrePuntoDeVenta(String nombrePuntoDeVenta) {
        this.nombrePuntoDeVenta = nombrePuntoDeVenta;
    }

    public LocalDateTime getFechaDeRecepcion() {
        return fechaDeRecepcion;
    }

    public void setFechaDeRecepcion(LocalDateTime fechaDeRecepcion) {
        this.fechaDeRecepcion = fechaDeRecepcion;
    }
}