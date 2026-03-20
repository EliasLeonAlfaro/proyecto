package com.example.proyecto.servicio;

import com.example.proyecto.producto.Producto;
import com.example.proyecto.repositorio.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;

    @Autowired
    public ProductoService(ProductoRepository productoRepository){
        this.productoRepository = productoRepository;
    }

    public List<Producto> getProductos(){
        return this.productoRepository.findAll();
    }

    public ResponseEntity<Object> newProducto(Producto producto) {
        Optional<Producto> res = productoRepository.findProductoByNombre(producto.getNombre());
        HashMap<String, Object> datos = new HashMap<>();

        if (res.isPresent()) {
            datos.put("error", true);
            datos.put("message", "Ya existe un producto con ese nombre");
            return new ResponseEntity<>(
                    datos,
                    HttpStatus.CONFLICT
            );
        }

        productoRepository.save(producto);
        datos.put("datos ingresados", producto);
        datos.put("message", "Se guardó con éxito");

        return new ResponseEntity<>(
                datos,
                HttpStatus.CREATED
        );
    }
}
