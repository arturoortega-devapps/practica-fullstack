package com.mx.devapps.productos.service;

import com.mx.devapps.productos.dto.ProductoDto;
import com.mx.devapps.productos.dto.ProductoRequestDto;
import com.mx.devapps.productos.dto.ProductoResponseDto;
import com.mx.devapps.productos.exception.InventarioNegativoException;
import com.mx.devapps.productos.exception.RecursoDuplicadoException;
import com.mx.devapps.productos.exception.RecursoNoEncontradoException;
import com.mx.devapps.productos.model.Categoria;
import com.mx.devapps.productos.model.Marca;
import com.mx.devapps.productos.model.Producto;
import com.mx.devapps.productos.repository.CategoriaRepository;
import com.mx.devapps.productos.repository.MarcaRepository;
import com.mx.devapps.productos.repository.ProductoRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoImp implements ProductoService{

    @Autowired
    private MarcaRepository marcaRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    @Transactional(readOnly = true)
    public Page<Producto> obtenerPaginado(Pageable pageable) {
        return productoRepository.findAll(pageable);
    }

    @Override
    public ProductoResponseDto crearProducto(ProductoDto dto) {
        productoRepository.findByNombre(dto.getNombre()).ifPresent(a->{
            throw new RecursoDuplicadoException("El Producto ya existe: " + dto.getNombre());
        });

        Marca marca = null;
        if (dto.getMarca() != null && dto.getMarca().getNombre() != null) {
            marca = marcaRepository.findByNombre(dto.getMarca().getNombre()).orElse(null);
        }

        Categoria categoria = null;
        if (dto.getCategoria() != null && dto.getCategoria().getNombre() != null) {
            categoria = categoriaRepository.findByNombre(dto.getCategoria().getNombre()).orElse(null);
        }

        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setMarca(marca);
        producto.setCategoria(categoria);
        producto.setPrecio(dto.getPrecio());
        producto.setExistencias(dto.getExistencias());
        producto.setActivo(true);

        Producto productoSave = productoRepository.save(producto);

        return new ProductoResponseDto(productoSave.getId(), productoSave.getNombre(),productoSave.getMarca(),productoSave.getCategoria(),productoSave.getPrecio(),productoSave.getExistencias(),productoSave.getActivo());
    }

    @Override
    public ProductoResponseDto buscarProducto(Long id) {
        Producto producto = productoRepository.findById(id).orElseThrow(()-> new RecursoNoEncontradoException("Producto no existente"));
        return new ProductoResponseDto(producto.getId(),producto.getNombre(),producto.getMarca(),producto.getCategoria(), producto.getPrecio(),producto.getExistencias(),producto.getActivo());
    }

    @Override
    public ProductoResponseDto editarProducto(Long id, ProductoRequestDto dto) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));

        producto.setNombre(dto.getNombre());
        producto.setMarca(dto.getMarca());
        producto.setCategoria(dto.getCategoria());
        producto.setPrecio(dto.getPrecio());
        producto.setExistencias(dto.getExistencias());

        productoRepository.save(producto);
        return new ProductoResponseDto(producto.getId(), producto.getNombre(),producto.getMarca(),producto.getCategoria(),producto.getPrecio(),producto.getExistencias(),producto.getActivo());
    }

    @Override
    public void cambiarEstado(Long id, boolean activo) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));
        producto.setActivo(activo);
        productoRepository.save(producto);
    }

    @Override
    public ProductoResponseDto ajustarInventario(Long id, int cantidad) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));
        int total = producto.getExistencias()+cantidad;
        if (total < 0) {
            throw new InventarioNegativoException("Inventario no puede ser negativo");
        }
        producto.setExistencias(total);
        productoRepository.save(producto);
        return new ProductoResponseDto(producto.getId(), producto.getNombre(),producto.getMarca(),producto.getCategoria(),producto.getPrecio(),producto.getExistencias(),producto.getActivo());
    }

    public List<Producto> listar(){
        return productoRepository.findAll();
    }
}
