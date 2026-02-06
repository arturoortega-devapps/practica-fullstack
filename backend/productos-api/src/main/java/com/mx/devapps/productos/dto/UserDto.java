package com.mx.devapps.productos.dto;

import com.mx.devapps.productos.model.UserRol;
import lombok.Data;

@Data
public class UserDto {
    private Long id;

    private String email;

    private String password;

    private UserRol rol;

    private String firsName;

    private String lastName;
}
