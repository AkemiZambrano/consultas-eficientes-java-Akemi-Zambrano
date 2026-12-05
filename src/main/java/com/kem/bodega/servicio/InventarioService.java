package com.kem.bodega.servicio;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kem.bodega.dto.InventarioCategoria;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class InventarioService {

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<InventarioCategoria> obtenerInventarioPorCategoria() {

        return em.createQuery("""
            SELECT new com.kem.bodega.dto.InventarioCategoria(
                p.categoria.id,
                COUNT(p),
                SUM(p.precio * p.stock)
            )
            FROM Producto p
            WHERE p.activo = true
            GROUP BY p.categoria.id
            ORDER BY p.categoria.id
        """, InventarioCategoria.class)
        .getResultList();
    }
}