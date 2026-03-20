package com.example.proyecto.repositorio;

import com.example.proyecto.producto.Producto;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

@Repository
public interface ProductoRepository  extends JpaRepository<Producto, Long> {
    Optional<Producto> findProductoByNombre(String nombre);
}
