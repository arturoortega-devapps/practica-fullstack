package com.mx.devapps.productos.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequestDto {
    @NotBlank(message = "El email del usuario es requerido")
    @Email(message = "El email no es válido")
    @Size(max = 100, message = "El email es demasiado largo")
    private String email;

    @NotBlank(message = "La contraseña es requerida")
    private String password;
}
