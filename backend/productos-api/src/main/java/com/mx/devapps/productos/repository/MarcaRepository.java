package com.mx.devapps.productos.repository;

import com.mx.devapps.productos.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MarcaRepository extends JpaRepository<Marca,Long> {
    Optional<Marca> findByNombre(String nombre);
}
