package com.lab.apis.controller;

import com.lab.apis.model.Pelicula;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final List<Pelicula> lista = new ArrayList<>();

    public PeliculaController() {
        lista.add(new Pelicula(1L, "Inception", "Christopher Nolan", "Ciencia ficciÃ³n", 2010));
        lista.add(new Pelicula(2L, "Titanic", "James Cameron", "Romance", 1997));
        lista.add(new Pelicula(3L, "The Matrix", "Lana y Lilly Wachowski", "Ciencia ficciÃ³n", 1999));
        lista.add(new Pelicula(4L, "Gladiator", "Ridley Scott", "AcciÃ³n", 2000));
        lista.add(new Pelicula(5L, "Coco", "Lee Unkrich", "AnimaciÃ³n", 2017));
    }

    @GetMapping
    public List<Pelicula> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pelicula> crear(@RequestBody Pelicula nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizar(@PathVariable Long id, @RequestBody Pelicula datos) {
        Pelicula existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setTitulo(datos.getTitulo());
        existente.setDirector(datos.getDirector());
        existente.setGenero(datos.getGenero());
        existente.setAnio(datos.getAnio());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pelicula> actualizarParcial(@PathVariable Long id, @RequestBody Pelicula datos) {
        Pelicula existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getTitulo() != null) existente.setTitulo(datos.getTitulo());
        if (datos.getDirector() != null) existente.setDirector(datos.getDirector());
        if (datos.getGenero() != null) existente.setGenero(datos.getGenero());
        if (datos.getAnio() != null) existente.setAnio(datos.getAnio());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
