package com.kem.bodega.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kem.bodega.dto.ProductoResumen;
import com.kem.bodega.servicio.ComparacionConsultaService;

@RestController
@RequestMapping("/api/comparacion")
public class ComparacionController {

    private final ComparacionConsultaService servicio;

    public ComparacionController(
            ComparacionConsultaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/streams")
    public List<ProductoResumen> consultarStreams() {
        return servicio.compararStreams();
    }

    @GetMapping("/servidor")
    public List<ProductoResumen> consultarServidor() {
        return servicio.compararServidor();
    }
}