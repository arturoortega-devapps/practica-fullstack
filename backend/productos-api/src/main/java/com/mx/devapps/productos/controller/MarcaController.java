package com.mx.devapps.productos.controller;

import com.mx.devapps.productos.model.Marca;
import com.mx.devapps.productos.repository.MarcaRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Tag(name = "Marcas", description = "API de Marcas")
@RequestMapping("/api/v0/marcas")
@CrossOrigin(origins = "http://localhost:4200")
@SecurityRequirement(name = "bearerAuth")  // para autenticacion en swagger
public class MarcaController {

    private final MarcaRepository marcaRepository;

    public MarcaController(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    //http://localhost:9003/api/v0/marcas
    @Operation(summary = "Obtener todas las marcas", description = "Obtiene todas las marcas")
    @GetMapping
    public List<Marca> listarMarcas() {
        return marcaRepository.findAll();
    }
}