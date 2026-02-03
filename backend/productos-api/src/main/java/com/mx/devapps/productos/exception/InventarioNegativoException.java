package com.mx.devapps.productos.exception;

public class InventarioNegativoException extends RuntimeException {
    public InventarioNegativoException(String mensaje){
        super(mensaje);
    }
}
