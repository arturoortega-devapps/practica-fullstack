package com.mx.devapps.productos.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class User implements {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Enumerated(EnumType.STRING) // --> Despues hago la tabla rol y
    private String rol;

    @Column(name = "firsName")
    private String firsName;

    @Column(name = "lastName")
    private String lastName;

}
