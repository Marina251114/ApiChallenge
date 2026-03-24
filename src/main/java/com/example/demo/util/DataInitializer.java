package com.example.demo.util;

import com.example.demo.entity.PuntoVenta;
import com.example.demo.entity.Costo; // O tu entidad Costo
import com.example.demo.service.PuntoVentaService;
import com.example.demo.service.CostoService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class DataInitializer {

    private final PuntoVentaService puntoVentaService;
    private final CostoService costoService;

    public DataInitializer(PuntoVentaService puntoVentaService, CostoService costoService) {
        this.puntoVentaService = puntoVentaService;
        this.costoService = costoService;
    }

    @EventListener(ApplicationReadyEvent.class)
public void cargarDatosIniciales() {
    // 1. Cargar Puntos de Venta
    Map<Integer, String> puntos = Map.of(
        1, "CABA", 2, "GBA_1", 3, "GBA_2", 4, "Santa Fe", 5, "Córdoba",
        6, "Misiones", 7, "Salta", 8, "Chubut", 9, "Santa Cruz", 10, "Catamarca"
    );

    puntos.forEach((id, nombre) -> {
        puntoVentaService.agregarPunto(new PuntoVenta(id, nombre));
    });

    // 2. Cargar Costos Iniciales (Grafo)
    int[][] costosIniciales = {
        {1,2,2}, {1,3,3}, {2,3,5}, {2,4,10}, {1,4,11}, {4,5,5},
        {2,5,14}, {6,7,32}, {8,9,11}, {10,7,5}, {3,8,10}, {5,8,30},
        {10,5,5}, {4,6,6}
    };

    for (int[] c : costosIniciales) {
        // Ida: Punto A -> Punto B
        costoService.agregarCosto(new Costo(c[0], c[1], (double) c[2]));
        
        // Vuelta: Punto B -> Punto A (Indispensable para Dijkstra)
        costoService.agregarCosto(new Costo(c[1], c[0], (double) c[2]));
    }

    System.out.println("✅ Datos iniciales cargados en Redis correctamente (Bidireccional).");
}
}