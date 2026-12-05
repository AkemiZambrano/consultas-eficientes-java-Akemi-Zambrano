package com.kem.bodega.servicio;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kem.bodega.dto.ProductoResumen;
import com.kem.bodega.modelo.Producto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class ComparacionConsultaService {

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<ProductoResumen> compararStreams() {

        // Recuperar todos los productos
        List<Producto> todos = em.createQuery(
                "SELECT p FROM Producto p",
                Producto.class
        ).getResultList();

        // Filtrar y procesar mediante Streams
        return todos.stream()
                .filter(p -> p.isActivo()
                        && p.getPrecio().compareTo(
                                new BigDecimal("4.00")) >= 0)
                .sorted(Comparator.comparing(Producto::getId))
                .limit(20)
                .map(p -> new ProductoResumen(
                        p.getId(),
                        p.getNombre(),
                        p.getPrecio()
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductoResumen> compararServidor() {

        return em.createQuery("""
                SELECT new com.kem.bodega.dto.ProductoResumen(
                    p.id,
                    p.nombre,
                    p.precio
                )
                FROM Producto p
                WHERE p.activo = true
                  AND p.precio >= :precioMinimo
                ORDER BY p.id
                """, ProductoResumen.class)
                .setParameter(
                        "precioMinimo",
                        new BigDecimal("4.00")
                )
                .setMaxResults(20)
                .getResultList();
    }
}