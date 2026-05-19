package com.example.ms_products.dto;
import lombok.Data;

@Data
public class StockResponseDTO {
    private String sku;
    private Integer cantidad;
    private Boolean disponible;
}