package com.ingeniuri.inventarioapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Le dice a Hibernate: "Convierte esta clase en una tabla"
@Table(name = "categorias") // Nombre de la tabla en la BD
@Data // Lombok: Genera Getters, Setters, toString, etc. automáticamente
@NoArgsConstructor // Lombok: Constructor vacío (requerido por JPA)
@AllArgsConstructor // Lombok: Constructor con todos los campos
public class Categoria {

    @Id // Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremental
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    private String descripcion;
}