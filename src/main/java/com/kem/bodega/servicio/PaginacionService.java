package com.kem.bodega.servicio;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kem.bodega.dto.ProductoResumen;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class PaginacionService {

    @PersistenceContext
    private EntityManager em;

    // PAGINACION POR CURSOR
    @Transactional(readOnly = true)
    public List<ProductoResumen> buscarPorCursor(
            Integer ultimoId, Integer tamano) {

        if (ultimoId == null || ultimoId < 0 ||
                tamano == null || tamano < 1 || tamano > 100) {
            throw new IllegalArgumentException(
                    "Parametros de paginacion invalidos");
        }

        return em.createQuery("""
                SELECT new com.kem.bodega.dto.ProductoResumen(
                    p.id, p.nombre, p.precio
                )
                FROM Producto p
                WHERE p.activo = true
                  AND p.id > :ultimoId
                ORDER BY p.id
                """, ProductoResumen.class)
                .setParameter("ultimoId", ultimoId)
                .setMaxResults(tamano)
                .getResultList();
    }

    // PAGINACION POR DESPLAZAMIENTO
    @Transactional(readOnly = true)
    public List<ProductoResumen> buscarPorDesplazamiento(
            Integer pagina, Integer tamano) {

        if (pagina == null || pagina < 1 ||
                tamano == null || tamano < 1 || tamano > 100) {
            throw new IllegalArgumentException(
                    "Parametros de paginacion invalidos");
        }

        int desplazamiento = Math.multiplyExact(
                pagina - 1, tamano);

        return em.createQuery("""
                SELECT new com.kem.bodega.dto.ProductoResumen(
                    p.id, p.nombre, p.precio
                )
                FROM Producto p
                WHERE p.activo = true
                ORDER BY p.id
                """, ProductoResumen.class)
                .setFirstResult(desplazamiento)
                .setMaxResults(tamano)
                .getResultList();
    }
}