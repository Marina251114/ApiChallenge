package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.List;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;

import com.example.demo.entity.PuntoVenta;

@Service
public class PuntoVentaService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final HashOperations<String, String, String> hashOps;
    
    // Nombre de la "llave" principal en Redis
    private static final String REDIS_KEY = "PUNTOS_VENTA";

    public PuntoVentaService(RedisTemplate<String, Object> redisTemplate) {
        // Inicializar con los datos proporcionados
        this.redisTemplate = redisTemplate;
        this.hashOps = redisTemplate.opsForHash();
        
        // Solo inicializamos si Redis está vacío para no pisar datos existentes
        if (Boolean.FALSE.equals(redisTemplate.hasKey(REDIS_KEY))) {
            inicializarDatos();
        }
    }

    private void inicializarDatos() {
        String[][] datosIniciales = {
            {"1", "CABA"}, {"2", "GBA_1"}, {"3", "GBA_2"}, 
            {"4", "Santa Fe"}, {"5", "Córdoba"}, {"6", "Misiones"},
            {"7", "Salta"}, {"8", "Chubut"}, {"9", "Santa Cruz"},
            {"10", "Catamarca"}
        };

        for (String[] dato : datosIniciales) {
            // Guardamos en Redis: HSET PUNTOS_VENTA "1" "CABA"
            hashOps.put(REDIS_KEY, dato[0], dato[1]);
        }
    }
    public List<PuntoVenta> obtenerTodos() {
        // Obtenemos todo el mapa de Redis
        Map<String, String> entries = hashOps.entries(REDIS_KEY);
        
        return entries.entrySet().stream()
                .map(e -> new PuntoVenta(Integer.parseInt(e.getKey()), e.getValue()))
                .toList();    }

    public PuntoVenta obtenerPunto(Integer id) {
        String nombre = hashOps.get(REDIS_KEY, id.toString());
        return (nombre != null) ? new PuntoVenta(id, nombre) : null;
    }

    public PuntoVenta agregarPunto(PuntoVenta punto) {
       if (punto.getId() == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        // Guardar/Actualizar en Redis
        hashOps.put(REDIS_KEY, punto.getId().toString(), punto.getNombre());
        return punto;
    }

	public PuntoVenta actualizarPunto(Integer id, PuntoVenta punto) {
	if (!hashOps.hasKey(REDIS_KEY, id.toString())) {
            throw new IllegalArgumentException("Punto de venta no encontrado");
        }
        punto.setId(id);
        hashOps.put(REDIS_KEY, id.toString(), punto.getNombre());
        return punto;
	}

	public void eliminarPunto(Integer id) {
	if (!hashOps.hasKey(REDIS_KEY, id.toString())) {
            throw new IllegalArgumentException("Punto de venta no encontrado");
        }
        hashOps.delete(REDIS_KEY, id.toString());
    }
}

