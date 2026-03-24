package com.example.demo.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
public class Costo {

    private Integer puntoA;
    
    private Integer puntoB;
   
    private Double costo;


    public Costo() { } // Constructor por defecto 

    public Costo(Integer puntoA, Integer puntoB, Double costo) {
        this.puntoA = puntoA;
        this.puntoB = puntoB;
        this.costo = costo;
    }
    @NonNull
    public Integer getPuntoA() {
        return puntoA;
    }
    
    public void setPuntoA(Integer puntoA) {
        this.puntoA = puntoA;
    }
    @NonNull
    public Integer getPuntoB() {
        return puntoB;
    }

    public void setPuntoB(Integer puntoB) {
        this.puntoB = puntoB;
    }
    
    
    public Double getCosto() {
        return costo;
    }

    
    public void setCosto(Double costo) {
        this.costo = costo;
    }

    
}
