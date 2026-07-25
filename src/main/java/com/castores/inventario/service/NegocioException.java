package com.castores.inventario.service;

/**
 * Excepcion para reglas de negocio (se muestra como mensaje de error en la vista).
 * Ej: "No se puede sacar una cantidad mayor a la que hay en inventario".
 */
public class NegocioException extends RuntimeException {
    public NegocioException(String message) {
        super(message);
    }
}
