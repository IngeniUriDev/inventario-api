package com.ingeniuri.inventarioapi.repository;

import com.ingeniuri.inventarioapi.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Le dice a Spring: "Gestiona esta interfaz como un componente"
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    // JpaRepository nos brinda métodos como: save(), findAll(), findById(), deleteById()
}