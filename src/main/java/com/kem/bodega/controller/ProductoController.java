package com.kem.bodega.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kem.bodega.dto.ProductoNombrePrecio;
import com.kem.bodega.repositorio.ProductoRepository;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping("/stock")
    public List<ProductoNombrePrecio> buscarPorStock(
            @RequestParam(defaultValue = "20") Integer minimo) {

        return productoRepository.buscarProductosPorStock(minimo);
    }
}