package com.kem.bodega.dto;

import java.math.BigDecimal;

public record InventarioCategoria(
    Integer categoriaId,
    Long productosActivos,
    BigDecimal valorInventario
) {}