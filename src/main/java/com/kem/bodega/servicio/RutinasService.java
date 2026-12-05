package com.kem.bodega.servicio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.kem.bodega.dto.ProductoResumen;

@Service
public class RutinasService {

    private final JdbcTemplate jdbcTemplate;

    public RutinasService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // INVOCAR FUNCION MEDIANTE SELECT
    public List<ProductoResumen> buscarPorFuncion(
            Integer categoriaId,
            BigDecimal precioMinimo) {

        return jdbcTemplate.query("""
                SELECT id, nombre, precio
                FROM demo_consultas.fn_productos_categoria(?, ?)
                ORDER BY id
                """,
                (rs, numeroFila) -> new ProductoResumen(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getBigDecimal("precio")
                ),
                categoriaId,
                precioMinimo
        );
    }

    // INVOCAR PROCEDIMIENTO MEDIANTE CALL
    public Long contarPorProcedimiento(Integer categoriaId) {

        return jdbcTemplate.queryForObject(
                "CALL demo_consultas.sp_contar_productos(?, ?)",
                (rs, numeroFila) -> rs.getLong("p_cantidad"),
                categoriaId,
                0L
        );
    }
}