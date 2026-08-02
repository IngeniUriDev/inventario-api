package com.ingeniuri.inventarioapi.repository;

import com.ingeniuri.inventarioapi.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Spring Data JPA es mágico: lee el nombre del método y genera el SQL solo.
    // Esto equivale a: SELECT * FROM productos WHERE categoria_id = ?
    List<Producto> findByCategoriaId(Long categoriaId);

    // Equivale a: SELECT * FROM productos WHERE stock < ?
    List<Producto> findByStockLessThan(Integer stock);
}