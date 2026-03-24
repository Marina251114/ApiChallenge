package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "acreditaciones")
public class Acreditaciones implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long idPuntoVenta;

    private BigDecimal importe;

    private LocalDateTime fechaDeRecepcion;

    private String nombrePuntoDeVenta;

    public Acreditaciones(Long idPuntoVenta, BigDecimal importe, LocalDateTime fechaDeRecepcion, String nombrePuntoDeVenta) {
        this.idPuntoVenta = idPuntoVenta;
        this.importe = importe;
        this.fechaDeRecepcion = fechaDeRecepcion;
        this.nombrePuntoDeVenta = nombrePuntoDeVenta;
    }
}