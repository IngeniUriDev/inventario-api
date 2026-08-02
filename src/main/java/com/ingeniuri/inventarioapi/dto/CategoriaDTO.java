package com.ingeniuri.inventarioapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaDTO {

    // No incluimos el 'id' aquí porque el ID lo genera la base de datos.
    // El cliente no debe enviarnos el ID al crear una categoría.

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "El nombre no puede exceder 50 caracteres")
    private String nombre;

    @Size(max = 255, message = "La descripción es muy larga")
    private String descripcion;
}