package com.lab.apis.controller;

import com.lab.apis.model.Estudiante;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final List<Estudiante> lista = new ArrayList<>();

    public EstudianteController() {
        lista.add(new Estudiante(1L, "Carlos", "LÃ³pez", "IngenierÃ­a en Sistemas", 20));
        lista.add(new Estudiante(2L, "MarÃ­a", "GarcÃ­a", "AdministraciÃ³n", 21));
        lista.add(new Estudiante(3L, "JosÃ©", "RamÃ­rez", "ContadurÃ­a", 19));
        lista.add(new Estudiante(4L, "Ana", "MartÃ­nez", "Derecho", 22));
        lista.add(new Estudiante(5L, "Luis", "HernÃ¡ndez", "IngenierÃ­a Industrial", 20));
    }

    @GetMapping
    public List<Estudiante> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Estudiante> crear(@RequestBody Estudiante nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id, @RequestBody Estudiante datos) {
        Estudiante existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setCarrera(datos.getCarrera());
        existente.setEdad(datos.getEdad());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarParcial(@PathVariable Long id, @RequestBody Estudiante datos) {
        Estudiante existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getNombre() != null) existente.setNombre(datos.getNombre());
        if (datos.getApellido() != null) existente.setApellido(datos.getApellido());
        if (datos.getCarrera() != null) existente.setCarrera(datos.getCarrera());
        if (datos.getEdad() != null) existente.setEdad(datos.getEdad());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
