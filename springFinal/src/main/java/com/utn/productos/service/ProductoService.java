package com.utn.productos.service;

import com.utn.productos.dto.*;
import com.utn.productos.exception.ProductoNotFoundException;
import com.utn.productos.model.*;
import com.utn.productos.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoResponseDTO crearProducto(ProductoDTO dto) {
        Producto producto = mapearAEntidad(dto);
        return mapearADTO(repository.save(producto));
    }

    public List<ProductoResponseDTO> obtenerTodos() {
        return repository.findAll().stream()
                .map(this::mapearADTO)
                .collect(Collectors.toList());
    }

    public ProductoResponseDTO obtenerPorId(Long id) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        return mapearADTO(producto);
    }

    public List<ProductoResponseDTO> obtenerPorCategoria(Categoria categoria) {
        return repository.findByCategoria(categoria)
                .stream()
                .map(this::mapearADTO)
                .collect(Collectors.toList());
    }

    public ProductoResponseDTO actualizarProducto(Long id, ProductoDTO dto) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setCategoria(dto.getCategoria());

        return mapearADTO(repository.save(producto));
    }

    public ProductoResponseDTO actualizarStock(Long id, Integer nuevoStock) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        producto.setStock(nuevoStock);
        return mapearADTO(repository.save(producto));
    }

    public void eliminarProducto(Long id) {
        if (!repository.existsById(id))
            throw new ProductoNotFoundException(id);
        repository.deleteById(id);
    }

    private Producto mapearAEntidad(ProductoDTO dto) {
        return Producto.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .categoria(dto.getCategoria())
                .build();
    }

    private ProductoResponseDTO mapearADTO(Producto producto) {
        return ProductoResponseDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .precio(producto.getPrecio())
                .stock(producto.getStock())
                .categoria(producto.getCategoria())
                .build();
    }
}
