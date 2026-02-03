package com.mx.devapps.productos.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nombre", nullable = false, length = 255, unique = true)
    private String nombre;

    @ManyToOne(optional = true)
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToOne(optional = true)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "existencias", nullable = false)
    private Integer existencias;

    @Column(name = "activo", nullable = false)
    private Boolean activo;

}
