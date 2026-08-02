package com.ingeniuri.inventarioapi.controller;

import com.ingeniuri.inventarioapi.dto.ProductoDTO;
import com.ingeniuri.inventarioapi.entity.Producto;
import com.ingeniuri.inventarioapi.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Endpoints para gestionar productos del inventario")
public class ProductoController {

    private final ProductoService productoService;

    @PostMapping
    @Operation(summary = "Crear un nuevo producto", description = "Crea un producto con nombre, precio, stock y categoría")
    @ApiResponse(responseCode = "201", description = "Producto creado exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @ApiResponse(responseCode = "404", description = "Categoría no encontrada")
    public ResponseEntity<Producto> crearProducto(@Valid @RequestBody ProductoDTO dto) {
        Producto nuevoProducto = productoService.crearProducto(dto);
        return new ResponseEntity<>(nuevoProducto, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los productos", description = "Devuelve una lista de todos los productos")
    @ApiResponse(responseCode = "200", description = "Lista de productos obtenida exitosamente")
    public ResponseEntity<List<Producto>> obtenerTodos() {
        return ResponseEntity.ok(productoService.obtenerTodos());
    }

    @GetMapping("/categoria/{categoriaId}")
    @Operation(summary = "Obtener productos por categoría", description = "Devuelve todos los productos de una categoría específica")
    @ApiResponse(responseCode = "200", description = "Productos encontrados")
    public ResponseEntity<List<Producto>> obtenerPorCategoria(@PathVariable Long categoriaId) {
        return ResponseEntity.ok(productoService.obtenerPorCategoria(categoriaId));
    }

    @GetMapping("/stock-bajo/{cantidad}")
    @Operation(summary = "Obtener productos con stock bajo", description = "Devuelve productos con stock menor a la cantidad especificada")
    @ApiResponse(responseCode = "200", description = "Productos con stock bajo encontrados")
    public ResponseEntity<List<Producto>> obtenerStockBajo(@PathVariable Integer cantidad) {
        return ResponseEntity.ok(productoService.obtenerStockBajo(cantidad));
    }
}