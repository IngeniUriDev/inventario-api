package com.ingeniuri.inventarioapi.service;

import com.ingeniuri.inventarioapi.dto.CategoriaDTO;
import com.ingeniuri.inventarioapi.entity.Categoria;
import com.ingeniuri.inventarioapi.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service // Le dice a Spring: "Esta clase contiene lógica de negocio, instánciala y gestiónala"
@RequiredArgsConstructor // Lombok: Genera un constructor con los campos 'final' (nuestro repositorio)
public class CategoriaService {

    private final CategoriaRepository categoriaRepository; // Inyección de Dependencias

    // Método para crear una categoría
    public Categoria crearCategoria(CategoriaDTO dto) {
        // 1. Convertimos el DTO en una Entidad
        Categoria categoria = new Categoria();
        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());

        // 2. Guardamos en la base de datos a través del repositorio
        return categoriaRepository.save(categoria);
    }

    // Método para obtener todas las categorías
    public List<Categoria> obtenerTodas() {
        return categoriaRepository.findAll();
    }
}