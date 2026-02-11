package com.mx.devapps.productos.controller;

import com.mx.devapps.productos.dto.ProductoDto;
import com.mx.devapps.productos.dto.ProductoRequestDto;
import com.mx.devapps.productos.dto.ProductoResponseDto;
import com.mx.devapps.productos.model.Producto;
import com.mx.devapps.productos.service.ProductoImp;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Tag(name = "Productos", description = "API de Productos")
@RestController
@RequestMapping("/api/v0/producto")
@CrossOrigin(origins = "http://localhost:4200")
@SecurityRequirement(name = "bearerAuth")  // para autenticacion en swagger
public class ProductoController {

    @Autowired
    ProductoImp productoImp;

    private static final Logger LOG = LoggerFactory.getLogger(ProductoController.class);

    //http://localhost:9003/api/v0/producto

   /* @GetMapping
    public ResponseEntity<List<Producto>> get(){
        return ResponseEntity.ok(productoImp.listar());
    }
*/
    //listar
    @Operation(summary = "Obtener todos los productos", description = "Obtener todos los productos")
    @GetMapping
    public ResponseEntity<Page<Producto>> listarProductos(Pageable pageable) {
        return ResponseEntity.ok(productoImp.obtenerPaginado(pageable));
    }

    //crear
    @Operation(summary = "Crear producto", description = "Crear producto")
    @PostMapping
    public ResponseEntity<ProductoResponseDto> save(@Valid @RequestBody ProductoDto dto){
        //System.out.println("guardar... " + dto);
        LOG.info("Request: "+dto);

        ResponseEntity<ProductoResponseDto> response = ResponseEntity.status(HttpStatus.CREATED).body(productoImp.crearProducto(dto));
        //System.out.println("Respuesta: " + response);
        LOG.info("GUARDAR--> Respuesta: "+response);

        return response;
    }

    //buscar producto
    @Operation(summary = "Buscar producto", description = "Buscar producto")
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> getId(@PathVariable Long id){
        //System.out.println("ID: " + id);
        LOG.info("Request: "+id);

        ResponseEntity<ProductoResponseDto> response = ResponseEntity.status(HttpStatus.OK).body(productoImp.buscarProducto(id));
        //System.out.println("Respuesta buscar producto: " + response);
        LOG.info("BUSCAR-ID--> Respuesta: "+response);
        return response;
    }

    //Actualizar producto
    @Operation(summary = "Actualizar producto", description = "Actualizar producto")
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> update(@PathVariable Long id, @RequestBody ProductoRequestDto dto){
        //System.out.println("data: " + dto);
        LOG.info("Request: "+id+" dto: "+dto);

        ResponseEntity<ProductoResponseDto> response = ResponseEntity.ok(productoImp.editarProducto(id, dto));

        //System.out.println("Respuesta actualizar producto: " + response);
        LOG.info("ACTUALIZAR--> Respuesta: "+response);
        return response;
    }

    // cambiar estado
    @Operation(summary = "Cambiar estado", description = "Cambiar estado del producto")
    @PatchMapping("/{id}/activar")
    public ResponseEntity<String> activarDesactivar(
            @PathVariable Long id,
            @RequestParam boolean activo) {

        productoImp.cambiarEstado(id, activo);

        String mensaje = "Producto " + (activo ? "activado" : "desactivado") + " exitosamente";


        ResponseEntity<String> response = ResponseEntity.status(HttpStatus.OK).body("mensaje: " + mensaje);
        //System.out.println("Respuesta cambio de estado: " + response);
        LOG.info("CAMBIAR-ESTADO--> Respuesta: "+response);
        return response;
    }

    //ajustar inventario
    @Operation(summary = "Ajustar inventario producto", description = "Ajustar inventario del producto")
    @PostMapping("/{id}/ajustar")
    public ResponseEntity<ProductoResponseDto> ajustarInventario(
            @PathVariable Long id,
            @RequestParam int cantidad) {

        ResponseEntity<ProductoResponseDto> response = ResponseEntity.ok(productoImp.ajustarInventario(id, cantidad));

        //System.out.println("Respuesta ajustar inventario: " + response);
        LOG.info("AJUSTAR-INVENTARIO--> Respuesta: "+response);
        return response;
    }
}
