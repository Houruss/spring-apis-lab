package com.lab.apis.controller;

import com.lab.apis.model.Vehiculo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    private final List<Vehiculo> lista = new ArrayList<>();

    public VehiculoController() {
        lista.add(new Vehiculo(1L, "Toyota", "Corolla", 2022, 145000.0));
        lista.add(new Vehiculo(2L, "Honda", "Civic", 2023, 175000.0));
        lista.add(new Vehiculo(3L, "Mazda", "CX-5", 2021, 210000.0));
        lista.add(new Vehiculo(4L, "Nissan", "Sentra", 2022, 135000.0));
        lista.add(new Vehiculo(5L, "Hyundai", "Tucson", 2024, 225000.0));
    }

    @GetMapping
    public List<Vehiculo> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Vehiculo> crear(@RequestBody Vehiculo nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Long id, @RequestBody Vehiculo datos) {
        Vehiculo existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setMarca(datos.getMarca());
        existente.setModelo(datos.getModelo());
        existente.setAnio(datos.getAnio());
        existente.setPrecio(datos.getPrecio());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizarParcial(@PathVariable Long id, @RequestBody Vehiculo datos) {
        Vehiculo existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getMarca() != null) existente.setMarca(datos.getMarca());
        if (datos.getModelo() != null) existente.setModelo(datos.getModelo());
        if (datos.getAnio() != null) existente.setAnio(datos.getAnio());
        if (datos.getPrecio() != null) existente.setPrecio(datos.getPrecio());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
