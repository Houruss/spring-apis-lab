package com.lab.apis.controller;

import com.lab.apis.model.Empleado;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final List<Empleado> lista = new ArrayList<>();

    public EmpleadoController() {
        lista.add(new Empleado(1L, "Ana LÃ³pez", "Gerente", 8500.0, "AdministraciÃ³n"));
        lista.add(new Empleado(2L, "Carlos PÃ©rez", "Desarrollador", 6500.0, "TecnologÃ­a"));
        lista.add(new Empleado(3L, "MarÃ­a GarcÃ­a", "Contadora", 6000.0, "Finanzas"));
        lista.add(new Empleado(4L, "JosÃ© RamÃ­rez", "DiseÃ±ador", 5500.0, "DiseÃ±o"));
        lista.add(new Empleado(5L, "Luis HernÃ¡ndez", "Vendedor", 4800.0, "Ventas"));
    }

    @GetMapping
    public List<Empleado> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Empleado> crear(@RequestBody Empleado nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizar(@PathVariable Long id, @RequestBody Empleado datos) {
        Empleado existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setNombre(datos.getNombre());
        existente.setPuesto(datos.getPuesto());
        existente.setSalario(datos.getSalario());
        existente.setDepartamento(datos.getDepartamento());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Empleado> actualizarParcial(@PathVariable Long id, @RequestBody Empleado datos) {
        Empleado existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getNombre() != null) existente.setNombre(datos.getNombre());
        if (datos.getPuesto() != null) existente.setPuesto(datos.getPuesto());
        if (datos.getSalario() != null) existente.setSalario(datos.getSalario());
        if (datos.getDepartamento() != null) existente.setDepartamento(datos.getDepartamento());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
