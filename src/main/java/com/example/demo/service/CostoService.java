package com.example.demo.service;


import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.util.*;
import com.example.demo.entity.Costo;
import com.example.demo.entity.PuntoVenta;
import com.example.demo.entity.RutaMinima;

@Service
public class CostoService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final PuntoVentaService puntoVentaService;

    public CostoService(RedisTemplate<String, Object> redisTemplate, PuntoVentaService puntoVentaService) {
        this.puntoVentaService = puntoVentaService;
        this.redisTemplate = redisTemplate;
        inicializarCostos();
    }

        private String key(Integer punto) {
        return "costos:" + punto;
    }

    private void inicializarCostos() {
        Object[][] costosIniciales = {
            {1, 2, 2.0}, {1, 3, 3.0}, {2, 3, 5.0},
            {2, 4, 10.0}, {1, 4, 11.0}, {4, 5, 5.0},
            {2, 5, 14.0}, {6, 7, 32.0}, {8, 9, 11.0},
            {10, 7, 5.0}, {3, 8, 10.0}, {5, 8, 30.0},
            {10, 5, 5.0}, {4, 6, 6.0}
        };

        for (Object[] costo : costosIniciales) {
            agregarCosto(new Costo(
                (Integer)costo[0], 
                (Integer)costo[1], 
                (Double)costo[2]
            ));
        }
    }

    public void agregarCosto(Costo costo) {
    // Usamos String.valueOf para asegurar que sea un String no nulo
    String idA = String.valueOf(costo.getPuntoA());
    String idB = String.valueOf(costo.getPuntoB());
    String valorCosto = String.valueOf(costo.getCosto());

    // Para quitar el warning, envolvemos en Objects.requireNonNull
    redisTemplate.opsForHash().put(
        "costos:" + idA, 
        Objects.requireNonNull(idB), 
        Objects.requireNonNull(valorCosto)
    );
    
    redisTemplate.opsForHash().put(
        "costos:" + idB, 
        Objects.requireNonNull(idA), 
        Objects.requireNonNull(valorCosto)
    );
}

public void eliminarCosto(Integer puntoA, Integer puntoB) {

    redisTemplate.opsForHash().delete(key(puntoA), puntoB.toString());
    redisTemplate.opsForHash().delete(key(puntoB), puntoA.toString());
    }

public Map<Integer, Double> obtenerCostosDirectos(Integer punto) {
        String redisKey = key(punto);
        Map<Object, Object> mapa = redisTemplate.opsForHash().entries(key(punto));

        // LOGS DE DIAGNÓSTICO
        System.out.println("🔎 Buscando en Redis la llave: [" + redisKey + "]");
        System.out.println("📦 Contenido encontrado: " + mapa);

        Map<Integer, Double> resultado = new HashMap<>();

        for (Map.Entry<Object, Object> entry : mapa.entrySet()) {
            resultado.put(
                    Integer.parseInt(entry.getKey().toString()),
                    Double.parseDouble(entry.getValue().toString())
            );
        }

        return resultado;
    }

public RutaMinima encontrarRutaMinima(Integer origen, Integer destino) {

        Map<Integer, Double> distancias = new HashMap<>();
        Map<Integer, Integer> predecesores = new HashMap<>();

        PriorityQueue<Map.Entry<Integer, Double>> cola =
                new PriorityQueue<>(Map.Entry.comparingByValue());

        Set<Integer> visitados = new HashSet<>();

        distancias.put(origen, 0.0);
        cola.offer(new AbstractMap.SimpleEntry<>(origen, 0.0));

        while (!cola.isEmpty()) {

            Integer actual = cola.poll().getKey();

            if (visitados.contains(actual))
                continue;

            visitados.add(actual);

            Map<Integer, Double> vecinos = obtenerCostosDirectos(actual);

            for (Map.Entry<Integer, Double> vecino : vecinos.entrySet()) {

                if (visitados.contains(vecino.getKey()))
                    continue;

                double nuevaDistancia =
                        distancias.get(actual) + vecino.getValue();

                if (nuevaDistancia <
                        distancias.getOrDefault(vecino.getKey(),
                                Double.POSITIVE_INFINITY)) {

                    distancias.put(vecino.getKey(), nuevaDistancia);
                    predecesores.put(vecino.getKey(), actual);

                    cola.offer(new AbstractMap.SimpleEntry<>(
                            vecino.getKey(),
                            nuevaDistancia
                    ));
                }
            }
        }

        Double costoTotal = distancias.get(destino);

        if (costoTotal == null || costoTotal.equals(Double.POSITIVE_INFINITY)) {
            return new RutaMinima(null, null,
                    "No existe ruta entre los puntos especificados");
        }

        List<String> ruta = new ArrayList<>();

        Integer actual = destino;

        while (actual != null) {

            PuntoVenta punto = puntoVentaService.obtenerPunto(actual);

            ruta.add(0, punto.getNombre());

            actual = predecesores.get(actual);
        }

        return new RutaMinima(ruta, costoTotal,
                "Ruta encontrada exitosamente");
    }
}
