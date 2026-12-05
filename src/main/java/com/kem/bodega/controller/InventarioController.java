package com.kem.bodega.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kem.bodega.dto.InventarioCategoria;
import com.kem.bodega.servicio.InventarioService;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioService servicio;

    public InventarioController(InventarioService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/categorias")
    public List<InventarioCategoria> obtenerInventario() {
        return servicio.obtenerInventarioPorCategoria();
    }
}