package com.lab.apis.controller;

import com.lab.apis.model.Curso;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final List<Curso> lista = new ArrayList<>();

    public CursoController() {
        lista.add(new Curso(1L, "ProgramaciÃ³n II", "Desarrollo de aplicaciones y APIs", 4, "Presencial"));
        lista.add(new Curso(2L, "MatemÃ¡tica Discreta", "Fundamentos de matemÃ¡tica para computaciÃ³n", 4, "Presencial"));
        lista.add(new Curso(3L, "Bases de Datos", "DiseÃ±o y administraciÃ³n de bases de datos", 4, "HÃ­brida"));
        lista.add(new Curso(4L, "Redes", "Fundamentos de redes de computadoras", 3, "Presencial"));
        lista.add(new Curso(5L, "IngenierÃ­a de Software", "Procesos y metodologÃ­as de software", 3, "Virtual"));
    }

    @GetMapping
    public List<Curso> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Curso> crear(@RequestBody Curso nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable Long id, @RequestBody Curso datos) {
        Curso existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setCreditos(datos.getCreditos());
        existente.setModalidad(datos.getModalidad());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Curso> actualizarParcial(@PathVariable Long id, @RequestBody Curso datos) {
        Curso existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getNombre() != null) existente.setNombre(datos.getNombre());
        if (datos.getDescripcion() != null) existente.setDescripcion(datos.getDescripcion());
        if (datos.getCreditos() != null) existente.setCreditos(datos.getCreditos());
        if (datos.getModalidad() != null) existente.setModalidad(datos.getModalidad());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
