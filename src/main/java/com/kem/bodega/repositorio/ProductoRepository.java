package com.kem.bodega.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kem.bodega.dto.ProductoCategoriaDto;
import com.kem.bodega.dto.ProductoNombrePrecio;
import com.kem.bodega.modelo.Producto;

public interface ProductoRepository
        extends JpaRepository<Producto, Integer> {

    @Query("""
        SELECT new com.kem.bodega.dto.ProductoNombrePrecio(
            p.nombre,
            p.precio
        )
        FROM Producto p
        WHERE p.activo = true
        AND p.stock > :stock
    """)
    List<ProductoNombrePrecio> buscarProductosPorStock(
        @Param("stock") Integer stock
    );

    @Query("""
    SELECT new com.kem.bodega.dto.ProductoCategoriaDto(
        p.id,
        p.nombre,
        c.nombre,
        p.precio,
        p.stock
    )
    FROM Producto p
    JOIN p.categoria c
    WHERE p.activo = true
    ORDER BY p.id
    """)
    List<ProductoCategoriaDto> buscarProductosConCategoria();

    @Query("""
    SELECT p
    FROM Producto p
    JOIN FETCH p.categoria
    WHERE p.activo = true
    ORDER BY p.id
    """)
    List<Producto> buscarProductosConCategoriaFetch();
}