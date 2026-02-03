package com.mx.devapps.productos.dto;

import com.mx.devapps.productos.model.Categoria;
import com.mx.devapps.productos.model.Marca;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductoDto {

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 255, message = "El nombre debe tener entre 3 y 255 caracteres")
    private String nombre;

    private Marca marca;

    private Categoria categoria;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @DecimalMax(value = "9999999.99", message = "El precio no puede exceder 9,999,999.99")
    private BigDecimal precio;

    @NotNull(message = "Las existencias son obligatorias")
    @Min(value = 0, message = "Las existencias no pueden ser negativas")
    @Max(value = 999, message = "Las existencias no pueden exceder 999")
    private Integer existencias;


}
