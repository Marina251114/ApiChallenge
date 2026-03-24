package com.example.demo.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.PuntoVenta;   
import com.example.demo.service.AcreditacionesService;
import com.example.demo.service.PuntoVentaService;

@RestController
@RequestMapping("/api")
public class PuntoVentaController {

    private final PuntoVentaService puntoVentaService;

    public PuntoVentaController(
            PuntoVentaService puntoVentaService,
            AcreditacionesService acreditacionesService) {

        this.puntoVentaService = puntoVentaService;
    }

    // -------------------------------
    // PUNTOS DE VENTA
    // -------------------------------

    @GetMapping("/puntos-venta")
    public List<PuntoVenta> obtenerTodos() {
        return puntoVentaService.obtenerTodos();
    }

    @PostMapping("/puntos-venta")
    public PuntoVenta agregarPunto(@RequestBody PuntoVenta puntoVenta) {
        return puntoVentaService.agregarPunto(puntoVenta);
    }

    @PutMapping("/puntos-venta/{id}")
    public PuntoVenta actualizar(@PathVariable Integer id,
                                 @RequestBody PuntoVenta puntoVenta) {

        return puntoVentaService.actualizarPunto(id, puntoVenta);
    }

    @DeleteMapping("/puntos-venta/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {

        puntoVentaService.eliminarPunto(id);

        return ResponseEntity.noContent().build();
    }

}