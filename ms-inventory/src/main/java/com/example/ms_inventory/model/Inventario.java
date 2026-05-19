package com.tuproyecto.msinventory.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "inventario")
@Data
public class Inventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String sku;
    private Integer cantidad;
    @Column(name = "ubicacion_almacen")
    private String ubicacionAlmacen;
}