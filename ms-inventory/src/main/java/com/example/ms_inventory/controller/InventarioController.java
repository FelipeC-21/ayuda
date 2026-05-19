package com.tuproyecto.msinventory.controller;

import com.tuproyecto.msinventory.model.Inventario;
import com.tuproyecto.msinventory.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/inventario")
public class InventarioController {

    @Autowired
    private InventarioRepository repository;

    @GetMapping("/sku/{sku}")
    public ResponseEntity<?> obtenerStockPorSku(@PathVariable String sku) {
        return repository.findBySku(sku)
            .map(inv -> {
                Map<String, Object> response = new HashMap<>();
                response.put("sku", inv.getSku());
                response.put("cantidad", inv.getCantidad());
                response.put("disponible", inv.getCantidad() > 0);
                return ResponseEntity.ok(response);
            })
            .orElse(ResponseEntity.notFound().build());
    }
}