package com.example.demo.controllers;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.AcreditacionesService;
import com.example.demo.entity.*;
import com.example.demo.dto.AcreditacionRequest;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/acreditaciones")
public class AcreditacionesController {

    private final AcreditacionesService acreditacionesService;

    public AcreditacionesController(AcreditacionesService acreditacionesService) {
        this.acreditacionesService = acreditacionesService;
    }

    // POST /api/acreditaciones
    @PostMapping
    public ResponseEntity<Acreditaciones> registrarAcreditacion(@RequestBody AcreditacionRequest request) {
        Acreditaciones nueva = acreditacionesService.procesarAcreditacion(
                request.getIdPuntoVenta(),
                request.getImporte());
        return ResponseEntity.status(201).body(nueva);
    }

    // GET /api/acreditaciones
    @GetMapping
    public ResponseEntity<List<Acreditaciones>> obtenerTodas() {
        return ResponseEntity.ok(acreditacionesService.obtenerTodas());
    }
}