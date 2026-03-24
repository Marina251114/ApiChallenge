package com.example.demo.controllers;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Costo;
import com.example.demo.entity.RutaMinima;
import com.example.demo.service.CostoService;

@RequestMapping("api/costos")
@RestController
public class CostoController {
    private final CostoService costoService;

    public CostoController(CostoService costoService) {
        this.costoService = costoService;
    }

    @PostMapping
    public ResponseEntity<String> agregarCosto(@RequestBody Costo costo) {
        costoService.agregarCosto(costo);
        return ResponseEntity.ok("Costo agregado correctamente");
    }

    @DeleteMapping("/{puntoA}/{puntoB}")  // ✅ coma → barra
    public ResponseEntity<String> eliminarCostos(
            @PathVariable Integer puntoA,
            @PathVariable Integer puntoB) {
        costoService.eliminarCosto(puntoA, puntoB);
        return ResponseEntity.ok("Costo eliminado correctamente");
    }

    @GetMapping("/directo/{punto}")
    public Map<Integer, Double> obtenerCostosDirectos(@PathVariable Integer punto) { // ✅ agregado @PathVariable
        return costoService.obtenerCostosDirectos(punto);
    }

    @GetMapping("/ruta-minima/{origen}/{destino}")
    public RutaMinima encontrarRutaMinima(@PathVariable Integer origen, @PathVariable Integer destino) {
        return costoService.encontrarRutaMinima(origen, destino);
    }

} 