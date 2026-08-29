package com.lab.apis.controller;

import com.lab.apis.model.Libro;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final List<Libro> lista = new ArrayList<>();

    public LibroController() {
        lista.add(new Libro(1L, "Cien aÃ±os de soledad", "Gabriel GarcÃ­a MÃ¡rquez", "Novela", 120.0));
        lista.add(new Libro(2L, "1984", "George Orwell", "DistopÃ­a", 95.0));
        lista.add(new Libro(3L, "El principito", "Antoine de Saint-ExupÃ©ry", "FantasÃ­a", 75.0));
        lista.add(new Libro(4L, "Don Quijote de la Mancha", "Miguel de Cervantes", "ClÃ¡sico", 150.0));
        lista.add(new Libro(5L, "Harry Potter y la piedra filosofal", "J. K. Rowling", "FantasÃ­a", 110.0));
    }

    @GetMapping
    public List<Libro> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Libro> crear(@RequestBody Libro nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @RequestBody Libro datos) {
        Libro existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setTitulo(datos.getTitulo());
        existente.setAutor(datos.getAutor());
        existente.setGenero(datos.getGenero());
        existente.setPrecio(datos.getPrecio());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Libro> actualizarParcial(@PathVariable Long id, @RequestBody Libro datos) {
        Libro existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getTitulo() != null) existente.setTitulo(datos.getTitulo());
        if (datos.getAutor() != null) existente.setAutor(datos.getAutor());
        if (datos.getGenero() != null) existente.setGenero(datos.getGenero());
        if (datos.getPrecio() != null) existente.setPrecio(datos.getPrecio());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
