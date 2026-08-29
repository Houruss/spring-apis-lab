package com.lab.apis.controller;

import com.lab.apis.model.Producto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final List<Producto> lista = new ArrayList<>();

    public ProductoController() {
        lista.add(new Producto(1L, "Laptop", 5500.0, "TecnologÃ­a"));
        lista.add(new Producto(2L, "Mouse", 150.0, "Accesorios"));
        lista.add(new Producto(3L, "Teclado", 300.0, "Accesorios"));
        lista.add(new Producto(4L, "Monitor", 1200.0, "TecnologÃ­a"));
        lista.add(new Producto(5L, "AudÃ­fonos", 450.0, "Audio"));
    }

    @GetMapping
    public List<Producto> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto datos) {
        Producto existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setNombre(datos.getNombre());
        existente.setPrecio(datos.getPrecio());
        existente.setCategoria(datos.getCategoria());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Producto> actualizarParcial(@PathVariable Long id, @RequestBody Producto datos) {
        Producto existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getNombre() != null) existente.setNombre(datos.getNombre());
        if (datos.getPrecio() != null) existente.setPrecio(datos.getPrecio());
        if (datos.getCategoria() != null) existente.setCategoria(datos.getCategoria());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
