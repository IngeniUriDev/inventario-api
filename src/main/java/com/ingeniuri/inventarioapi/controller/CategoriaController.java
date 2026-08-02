package com.ingeniuri.inventarioapi.controller;

import com.ingeniuri.inventarioapi.dto.CategoriaDTO;
import com.ingeniuri.inventarioapi.entity.Categoria;
import com.ingeniuri.inventarioapi.service.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController // Combina @Controller y @ResponseBody (devuelve JSON, no vistas HTML)
@RequestMapping("/api/categorias") // La URL base para este controlador
@RequiredArgsConstructor
@Tag(name = "Categorías", description = "Endpoints para gestionar categorías de productos")

public class CategoriaController {

    private final CategoriaService categoriaService;

    @PostMapping
    @Operation(summary = "Crear una nueva categoría", description = "Crea una categoría con nombre y descripción")
    @ApiResponse(responseCode = "201", description = "Categoría creada exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public ResponseEntity<Categoria> crearCategoria(@Valid @RequestBody CategoriaDTO dto) {
        Categoria nuevaCategoria = categoriaService.crearCategoria(dto);
        return new ResponseEntity<>(nuevaCategoria, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todas las categorías", description = "Devuelve una lista de todas las categorías registradas")
    @ApiResponse(responseCode = "200", description = "Lista de categorías obtenida exitosamente")
    public ResponseEntity<List<Categoria>> obtenerTodas() {
        return ResponseEntity.ok(categoriaService.obtenerTodas());
    }
}