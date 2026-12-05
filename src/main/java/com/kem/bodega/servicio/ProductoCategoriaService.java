package com.kem.bodega.servicio;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kem.bodega.dto.ProductoCategoriaDto;
import com.kem.bodega.modelo.Producto;
import com.kem.bodega.repositorio.ProductoRepository;

@Service
public class ProductoCategoriaService {

    private final ProductoRepository repository;

    public ProductoCategoriaService(ProductoRepository repository) {
        this.repository = repository;
    }

    // Alternativa 1: Proyección mediante JOIN
    @Transactional(readOnly = true)
    public List<ProductoCategoriaDto> obtenerConJoin() {
        return repository.buscarProductosConCategoria();
    }

    // Alternativa 2: Recuperación mediante JOIN FETCH
    @Transactional(readOnly = true)
    public List<ProductoCategoriaDto> obtenerConFetch() {

        List<Producto> productos =
                repository.buscarProductosConCategoriaFetch();

        return productos.stream()
                .map(p -> new ProductoCategoriaDto(
                        p.getId(),
                        p.getNombre(),
                        p.getCategoria().getNombre(),
                        p.getPrecio(),
                        p.getStock()
                ))
                .toList();
    }
}