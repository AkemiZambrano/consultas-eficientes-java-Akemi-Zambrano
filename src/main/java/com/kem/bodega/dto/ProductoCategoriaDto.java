package com.kem.bodega.dto;

import java.math.BigDecimal;

public record ProductoCategoriaDto(
    Integer id,
    String nombre,
    String categoria,
    BigDecimal precio,
    Integer stock
) {}