package com.lab.apis.controller;

import com.lab.apis.model.Cliente;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final List<Cliente> lista = new ArrayList<>();

    public ClienteController() {
        lista.add(new Cliente(1L, "Juan", "PÃ©rez", "juan.perez@email.com", "5555-1001"));
        lista.add(new Cliente(2L, "MarÃ­a", "LÃ³pez", "maria.lopez@email.com", "5555-1002"));
        lista.add(new Cliente(3L, "Carlos", "GÃ³mez", "carlos.gomez@email.com", "5555-1003"));
        lista.add(new Cliente(4L, "Ana", "RamÃ­rez", "ana.ramirez@email.com", "5555-1004"));
        lista.add(new Cliente(5L, "Luis", "MartÃ­nez", "luis.martinez@email.com", "5555-1005"));
    }

    @GetMapping
    public List<Cliente> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cliente> crear(@RequestBody Cliente nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id, @RequestBody Cliente datos) {
        Cliente existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setCorreo(datos.getCorreo());
        existente.setTelefono(datos.getTelefono());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Cliente> actualizarParcial(@PathVariable Long id, @RequestBody Cliente datos) {
        Cliente existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getNombre() != null) existente.setNombre(datos.getNombre());
        if (datos.getApellido() != null) existente.setApellido(datos.getApellido());
        if (datos.getCorreo() != null) existente.setCorreo(datos.getCorreo());
        if (datos.getTelefono() != null) existente.setTelefono(datos.getTelefono());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
