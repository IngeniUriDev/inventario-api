package com.ingeniuri.inventarioapi.service;

import com.ingeniuri.inventarioapi.dto.ProductoDTO;
import com.ingeniuri.inventarioapi.entity.Categoria;
import com.ingeniuri.inventarioapi.entity.Producto;
import com.ingeniuri.inventarioapi.exception.ResourceNotFoundException;
import com.ingeniuri.inventarioapi.repository.CategoriaRepository;
import com.ingeniuri.inventarioapi.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository; // Necesitamos validar que la categoría exista

    public Producto crearProducto(ProductoDTO dto) {
        // 1. Verificar que la categoría exista en la BD
        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + dto.getCategoriaId()));

        // 2. Mapear DTO a Entidad
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setCategoria(categoria); // Asignamos el objeto categoría, no solo el ID

        // 3. Guardar
        return productoRepository.save(producto);
    }

    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public List<Producto> obtenerPorCategoria(Long categoriaId) {
        return productoRepository.findByCategoriaId(categoriaId);
    }

    public List<Producto> obtenerStockBajo(Integer cantidad) {
        return productoRepository.findByStockLessThan(cantidad);
    }
}