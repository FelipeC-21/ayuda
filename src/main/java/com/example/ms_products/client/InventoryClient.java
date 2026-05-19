package com.example.ms_products.client;

import com.example.ms_products.dto.StockResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Apunta directamente al puerto de ms-inventory
@FeignClient(name = "ms-inventory", url = "http://localhost:8082/api/v1/inventario")
public interface InventoryClient {

    @GetMapping("/sku/{sku}")
    StockResponseDTO obtenerStockPorSku(@PathVariable("sku") String sku);
}