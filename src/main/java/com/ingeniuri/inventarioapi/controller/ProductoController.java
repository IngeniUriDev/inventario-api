package com.ingeniuri.inventarioapi.controller;

import com.ingeniuri.inventarioapi.dto.ProductoDTO;
import com.ingeniuri.inventarioapi.entity.Producto;
import com.ingeniuri.inventarioapi.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @PostMapping
    public ResponseEntity<Producto> crearProducto(@Valid @RequestBody ProductoDTO dto) {
        Producto nuevoProducto = productoService.crearProducto(dto);
        return new ResponseEntity<>(nuevoProducto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Producto>> obtenerTodos() {
        return ResponseEntity.ok(productoService.obtenerTodos());
    }

    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<Producto>> obtenerPorCategoria(@PathVariable Long categoriaId) {
        return ResponseEntity.ok(productoService.obtenerPorCategoria(categoriaId));
    }

    @GetMapping("/stock-bajo/{cantidad}")
    public ResponseEntity<List<Producto>> obtenerStockBajo(@PathVariable Integer cantidad) {
        return ResponseEntity.ok(productoService.obtenerStockBajo(cantidad));
    }
}