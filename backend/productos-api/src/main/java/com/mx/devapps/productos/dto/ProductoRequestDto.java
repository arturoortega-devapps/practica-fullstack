package com.mx.devapps.productos.dto;

import com.mx.devapps.productos.model.Categoria;
import com.mx.devapps.productos.model.Marca;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoRequestDto {
    private String nombre;

    private Marca marca;

    private Categoria categoria;

    private BigDecimal precio;

    private Integer existencias;

    private Boolean activo;
}
