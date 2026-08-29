package com.lab.apis.controller;

import com.lab.apis.model.Pedido;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final List<Pedido> lista = new ArrayList<>();

    public PedidoController() {
        lista.add(new Pedido(1L, "Juan PÃ©rez", "Laptop", 1, 5500.0, "PENDIENTE"));
        lista.add(new Pedido(2L, "MarÃ­a LÃ³pez", "Mouse", 2, 300.0, "CONFIRMADO"));
        lista.add(new Pedido(3L, "Carlos GÃ³mez", "Teclado", 1, 300.0, "ENVIADO"));
        lista.add(new Pedido(4L, "Ana RamÃ­rez", "Monitor", 2, 2400.0, "PENDIENTE"));
        lista.add(new Pedido(5L, "Luis MartÃ­nez", "AudÃ­fonos", 3, 1350.0, "ENTREGADO"));
    }

    @GetMapping
    public List<Pedido> obtenerTodos() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPorId(@PathVariable Long id) {
        return lista.stream().filter(x -> x.getId().equals(id)).findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody Pedido nuevo) {
        long nuevoId = lista.stream().mapToLong(x -> x.getId()).max().orElse(0) + 1;
        nuevo.setId(nuevoId);
        lista.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizar(@PathVariable Long id, @RequestBody Pedido datos) {
        Pedido existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setCliente(datos.getCliente());
        existente.setProducto(datos.getProducto());
        existente.setCantidad(datos.getCantidad());
        existente.setTotal(datos.getTotal());
        existente.setEstado(datos.getEstado());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pedido> actualizarParcial(@PathVariable Long id, @RequestBody Pedido datos) {
        Pedido existente = lista.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (existente == null) return ResponseEntity.notFound().build();
        if (datos.getCliente() != null) existente.setCliente(datos.getCliente());
        if (datos.getProducto() != null) existente.setProducto(datos.getProducto());
        if (datos.getCantidad() != null) existente.setCantidad(datos.getCantidad());
        if (datos.getTotal() != null) existente.setTotal(datos.getTotal());
        if (datos.getEstado() != null) existente.setEstado(datos.getEstado());
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = lista.removeIf(x -> x.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
