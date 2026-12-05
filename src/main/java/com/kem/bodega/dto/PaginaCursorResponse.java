package com.kem.bodega.dto;

import java.util.List;

public record PaginaCursorResponse(
    List<ProductoResumen> productos,
    Integer ultimoIdEnviado,
    Integer nuevoUltimoId,
    Integer filasDevueltas
) {}