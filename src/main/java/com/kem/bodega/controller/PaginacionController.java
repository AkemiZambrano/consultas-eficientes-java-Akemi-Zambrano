package com.kem.bodega.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kem.bodega.dto.PaginaCursorResponse;
import com.kem.bodega.dto.ProductoResumen;
import com.kem.bodega.servicio.PaginacionService;

@RestController
@RequestMapping("/api/paginacion")
public class PaginacionController {

    private final PaginacionService servicio;

    public PaginacionController(PaginacionService servicio) {
        this.servicio = servicio;
    }

    // PAGINACION POR CURSOR
    @GetMapping("/cursor")
    public PaginaCursorResponse paginarCursor(
            @RequestParam(defaultValue = "0") Integer ultimoId,
            @RequestParam(defaultValue = "2") Integer tamano) {

        List<ProductoResumen> productos =
                servicio.buscarPorCursor(ultimoId, tamano);

        Integer nuevoUltimoId = productos.isEmpty()
                ? ultimoId
                : productos.get(productos.size() - 1).id();

        return new PaginaCursorResponse(
                productos,
                ultimoId,
                nuevoUltimoId,
                productos.size()
        );
    }

    // PAGINACION POR DESPLAZAMIENTO
    @GetMapping("/offset")
    public List<ProductoResumen> paginarOffset(
            @RequestParam(defaultValue = "1") Integer pagina,
            @RequestParam(defaultValue = "2") Integer tamano) {

        return servicio.buscarPorDesplazamiento(
                pagina, tamano);
    }
}