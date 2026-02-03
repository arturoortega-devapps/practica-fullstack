package com.mx.devapps.productos.service;

import com.mx.devapps.productos.dto.ProductoDto;
import com.mx.devapps.productos.dto.ProductoRequestDto;
import com.mx.devapps.productos.dto.ProductoResponseDto;
import com.mx.devapps.productos.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductoService {

    Page<Producto> obtenerPaginado(Pageable pageable);

    ProductoResponseDto crearProducto(ProductoDto dto);

    ProductoResponseDto buscarProducto(Long id);

    ProductoResponseDto editarProducto(Long id, ProductoRequestDto dto);

    void cambiarEstado(Long id,boolean activo);

    ProductoResponseDto ajustarInventario(Long id, int cantidad);
}
