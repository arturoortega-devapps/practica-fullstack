package com.mx.devapps.productos.controller;

import com.mx.devapps.productos.dto.ProductoDto;
import com.mx.devapps.productos.dto.ProductoRequestDto;
import com.mx.devapps.productos.dto.ProductoResponseDto;
import com.mx.devapps.productos.model.Producto;
import com.mx.devapps.productos.service.ProductoImp;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v0/producto")
public class ProductoController {

    @Autowired
    ProductoImp productoImp;

    //http://localhost:9003/api/v0/producto

   /* @GetMapping
    public ResponseEntity<List<Producto>> get(){
        return ResponseEntity.ok(productoImp.listar());
    }
*/
    //listar
    @GetMapping
    public ResponseEntity<Page<Producto>> listarProductos(Pageable pageable) {
        return ResponseEntity.ok(productoImp.obtenerPaginado(pageable));
    }

    //crear
    @PostMapping
    public  ResponseEntity<ProductoResponseDto> save(@Valid @RequestBody ProductoDto dto){
        System.out.println("guardar... " + dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoImp.crearProducto(dto));
    }
    //buscar producto
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> getId(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(productoImp.buscarProducto(id));
    }

    //Actualizar producto
    @PutMapping("/{id}")
    public  ResponseEntity<ProductoResponseDto> update (@PathVariable Long id, @RequestBody ProductoRequestDto dto){
        return ResponseEntity.ok(productoImp.editarProducto(id, dto));
    }

    // cambiar estado
    @PatchMapping("/{id}/activar")
    public ResponseEntity<String> activarDesactivar(
            @PathVariable Long id,
            @RequestParam boolean activo) {
        productoImp.cambiarEstado(id, activo);
        return ResponseEntity.status(HttpStatus.OK).body("mensaje: Producto activado/desactivado exitosamente");
    }

    //ajustar inventario
    @PostMapping("/{id}/ajustar")
    public ResponseEntity<ProductoResponseDto> ajustarInventario(
            @PathVariable Long id,
            @RequestParam int cantidad) {
        return ResponseEntity.ok(productoImp.ajustarInventario(id, cantidad));
    }
}
