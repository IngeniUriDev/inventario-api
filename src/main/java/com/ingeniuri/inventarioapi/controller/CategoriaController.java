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

@RestController // Combina @Controller y @ResponseBody (devuelve JSON, no vistas HTML)
@RequestMapping("/api/categorias") // La URL base para este controlador
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;

    // POST: Crear una categoría
    @PostMapping
    public ResponseEntity<Categoria> crearCategoria(@Valid @RequestBody CategoriaDTO dto) {
        Categoria nuevaCategoria = categoriaService.crearCategoria(dto);
        // 201 Created es el código HTTP estándar para "recurso creado exitosamente"
        return new ResponseEntity<>(nuevaCategoria, HttpStatus.CREATED);
    }

    // GET: Obtener todas las categorías
    @GetMapping
    public ResponseEntity<List<Categoria>> obtenerTodas() {
        return ResponseEntity.ok(categoriaService.obtenerTodas());
    }
}