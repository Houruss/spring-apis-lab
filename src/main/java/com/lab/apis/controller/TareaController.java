package com.lab.apis.controller;

import com.lab.apis.model.Tarea;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final List<Tarea> lista = new ArrayList<>();

    public TareaController() {
        lista.add(new Tarea(1L, "Estudiar Spring", "Repasar APIs REST", "Alta", false));
        lista.add(new Tarea(2L, "Hacer laboratorio", "Completar Laboratorio V", "Alta", false));
        lista.add(new Tarea(3L, "Probar Postman", "Realizar pruebas CRUD", "Media", true));
        lista.add(new Tarea(4L, "Subir a GitHub", "Publicar el repositorio", "Alta", false));
        lista.add(new Tarea(5L, "Preparar PDF", "Crear documento de evidencias", "Media", false));
    }

    @GetMapping
    public List<Tarea> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Tarea> crear(@RequestBody Tarea nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizar(@PathVariable Long id, @RequestBody Tarea datos) {
        Tarea existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setTitulo(datos.getTitulo());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrioridad(datos.getPrioridad());
        existente.setCompletada(datos.getCompletada());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Tarea> actualizarParcial(@PathVariable Long id, @RequestBody Tarea datos) {
        Tarea existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getTitulo() != null) existente.setTitulo(datos.getTitulo());
        if (datos.getDescripcion() != null) existente.setDescripcion(datos.getDescripcion());
        if (datos.getPrioridad() != null) existente.setPrioridad(datos.getPrioridad());
        if (datos.getCompletada() != null) existente.setCompletada(datos.getCompletada());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
