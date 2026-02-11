package com.mx.devapps.productos.controller;

import com.mx.devapps.productos.dto.LoginRequestDto;
import com.mx.devapps.productos.dto.LoginResponseDto;
import com.mx.devapps.productos.dto.UserRequestDto;
import com.mx.devapps.productos.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Auth", description = "API para loging y registrar usuario")
@RequestMapping("/api/v0/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    private static final Logger LOG = LoggerFactory.getLogger(AuthController.class);

    //http://localhost:9003/api/v0/auth
    @Operation(summary = "Login de usuario", description = "Autentica un usuario y retorna un token JWT")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login (@Valid @RequestBody LoginRequestDto request){
        String token = authService.login(request);
        LOG.info("Token: {}", token);
        ResponseEntity<LoginResponseDto> response = ResponseEntity.ok(new LoginResponseDto(token));
        LOG.info("Response: "+response);
        return response;
    }

    @Operation(summary = "Registrar usuario", description = "Registra un nuevo usuario al sistema")
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody UserRequestDto request){
        authService.register(request);
        return ResponseEntity.ok("Usuario registrado correctamente");
    }
}
