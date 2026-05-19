package com.example.ms_products.controller;

import com.example.ms_products.client.InventoryClient;
import com.example.ms_products.dto.StockResponseDTO;
import com.example.ms_products.model.Producto;
import com.example.ms_products.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private InventoryClient inventoryClient;

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerProductoDetalle(@PathVariable Long id) {
        Producto producto = productoRepository.findById(id).orElse(null);

        if (producto == null) {
            return ResponseEntity.notFound().build();
        }

        // PASO CLAVE: ms-products viaja HTTP al puerto 8082 a buscar el stock
        StockResponseDTO stockInfo = inventoryClient.obtenerStockPorSku(producto.getSku());

        // Construimos una respuesta
        Map<String, Object> respuestaFinal = new HashMap<>();
        respuestaFinal.put("id", producto.getId());
        respuestaFinal.put("sku", producto.getSku());
        respuestaFinal.put("nombre", producto.getNombre());
        respuestaFinal.put("precio", producto.getPrecio());
        respuestaFinal.put("stockDisponible", stockInfo != null ? stockInfo.getCantidad() : 0);
        respuestaFinal.put("enStock", stockInfo != null && stockInfo.getDisponible());

        return ResponseEntity.ok(respuestaFinal);
    }
}