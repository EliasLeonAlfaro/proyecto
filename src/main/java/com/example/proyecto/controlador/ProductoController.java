package com.example.proyecto.controlador;

import com.example.proyecto.producto.Producto;
import com.example.proyecto.servicio.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/productos")
public class ProductoController {
    private final ProductoService productoService;
    @Autowired
    public ProductoController (ProductoService productoService){
        this.productoService = productoService;

    }
    @GetMapping
    public List<Producto> getProducto(){
        return productoService.getProductos();
    }

    @PostMapping
    public ResponseEntity<Object> registrarProducto(@RequestBody Producto producto){
        return this.productoService.newProducto(producto);
    }

}
