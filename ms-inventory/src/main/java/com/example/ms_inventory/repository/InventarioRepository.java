package com.tuproyecto.msinventory.repository;

import com.tuproyecto.msinventory.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InventarioRepository extends JpaRepository<Inventario, Long> {
    Optional<Inventario> findBySku(String sku); // Query derivada automática
}