package com.kem.bodega.dto;

import java.math.BigDecimal;

public record ProductoNombrePrecio(
    String nombre,
    BigDecimal precio
) {}