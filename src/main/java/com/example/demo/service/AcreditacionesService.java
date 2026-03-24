package com.example.demo.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.AcreditacionRequest;
import com.example.demo.entity.Acreditaciones;
import com.example.demo.mapper.AcreditacionMapper;
import com.example.demo.repository.AcreditacionRepositorio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;

@Service

public class AcreditacionesService {

    private final AcreditacionRepositorio repositorio;
    private final RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private AcreditacionMapper mapper;
    @Autowired
    private AcreditacionRepositorio repository;

    public AcreditacionesService(
            AcreditacionRepositorio repositorio,
            RedisTemplate<String, Object> redisTemplate) {

        this.repositorio = repositorio;
        this.redisTemplate = redisTemplate;
    }

    public Acreditaciones procesarAcreditacion(Long idPuntoVenta, BigDecimal importe) {

        // Consultar Redis
        String nombrePos = (String) redisTemplate
                .opsForHash()
                .get("PUNTOS_VENTA", idPuntoVenta.toString());

        //  Validar existencia
        if (nombrePos == null) {
            throw new IllegalArgumentException(
                    "El punto de venta " + idPuntoVenta + " no existe en Redis");
        }

      // Crear DTO
        AcreditacionRequest nuevaAcreditacion = new AcreditacionRequest(
            idPuntoVenta,
            importe,
            LocalDateTime.now(),
            nombrePos
        );

//  Convertir a Entity y Guardar (En el Service)
        Acreditaciones entidad = mapper.toEntity(nuevaAcreditacion);
        repository.save(entidad);
        return entidad;
    }

    public List<Acreditaciones> obtenerTodas() {
        return repositorio.findAll();
    }
}