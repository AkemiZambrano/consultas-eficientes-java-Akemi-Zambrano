package com.kem.bodega.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kem.bodega.dto.ProductoCategoriaDto;
import com.kem.bodega.servicio.ProductoCategoriaService;

@RestController
@RequestMapping("/api/productos")
public class ProductoCategoriaController {

    private final ProductoCategoriaService servicio;

    public ProductoCategoriaController(
            ProductoCategoriaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/categorias")
    public List<ProductoCategoriaDto> obtenerConJoin() {
        return servicio.obtenerConJoin();
    }

    @GetMapping("/categorias-fetch")
    public List<ProductoCategoriaDto> obtenerConFetch() {
        return servicio.obtenerConFetch();
    }
}