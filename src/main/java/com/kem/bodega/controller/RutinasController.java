package com.kem.bodega.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kem.bodega.dto.ProductoResumen;
import com.kem.bodega.servicio.RutinasService;

@RestController
@RequestMapping("/api/rutinas")
public class RutinasController {

    private final RutinasService servicio;

    public RutinasController(RutinasService servicio) {
        this.servicio = servicio;
    }

    // CONSULTA MEDIANTE FUNCION
    @GetMapping("/funcion")
    public List<ProductoResumen> buscarPorFuncion(
            @RequestParam(defaultValue = "1") Integer categoriaId,
            @RequestParam(defaultValue = "4.00") BigDecimal precioMinimo) {

        return servicio.buscarPorFuncion(
                categoriaId,
                precioMinimo
        );
    }

    // CONSULTA MEDIANTE PROCEDIMIENTO
    @GetMapping("/procedimiento")
    public Long contarPorProcedimiento(
            @RequestParam(defaultValue = "1") Integer categoriaId) {

        return servicio.contarPorProcedimiento(categoriaId);
    }
}