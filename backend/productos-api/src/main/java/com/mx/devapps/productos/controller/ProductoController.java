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

@CrossOrigin(origins = "http://localhost:4200")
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
    public ResponseEntity<ProductoResponseDto> save(@Valid @RequestBody ProductoDto dto){
        System.out.println("guardar... " + dto);

        ResponseEntity<ProductoResponseDto> response = ResponseEntity.status(HttpStatus.CREATED).body(productoImp.crearProducto(dto));
        System.out.println("Respuesta: " + response);
        return response;
    }

    //buscar producto
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> getId(@PathVariable Long id){
        System.out.println("ID: " + id);

        ResponseEntity<ProductoResponseDto> response = ResponseEntity.status(HttpStatus.OK).body(productoImp.buscarProducto(id));
        System.out.println("Respuesta buscar producto: " + response);

        return response;
    }

    //Actualizar producto
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> update(@PathVariable Long id, @RequestBody ProductoRequestDto dto){
        System.out.println("data: " + dto);

        ResponseEntity<ProductoResponseDto> response = ResponseEntity.ok(productoImp.editarProducto(id, dto));

        System.out.println("Respuesta actualizar producto: " + response);

        return response;
    }

    // cambiar estado
    @PatchMapping("/{id}/activar")
    public ResponseEntity<String> activarDesactivar(
            @PathVariable Long id,
            @RequestParam boolean activo) {

        productoImp.cambiarEstado(id, activo);

        String mensaje = "Producto " + (activo ? "activado" : "desactivado") + " exitosamente";


        ResponseEntity<String> response = ResponseEntity.status(HttpStatus.OK).body("mensaje: " + mensaje);
        System.out.println("Respuesta cambio de estado: " + response);
        return response;
    }

    //ajustar inventario
    @PostMapping("/{id}/ajustar")
    public ResponseEntity<ProductoResponseDto> ajustarInventario(
            @PathVariable Long id,
            @RequestParam int cantidad) {

        ResponseEntity<ProductoResponseDto> response = ResponseEntity.ok(productoImp.ajustarInventario(id, cantidad));

        System.out.println("Respuesta ajustar inventario: " + response);

        return response;
    }
}
