package com.mx.devapps.productos.dto;

import com.mx.devapps.productos.model.Categoria;
import com.mx.devapps.productos.model.Marca;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class ProductoResponseDto {

    private Long id;

    private String nombre;

    private Marca marca;

    private Categoria categoria;

    private BigDecimal precio;

    private Integer existencias;

    private Boolean activo;
}
