package com.jialiahong.store_jialiahong_api.exception;

/**
 * Se lanza cuando se busca un recurso (cliente, factura) que no existe.
 * El GlobalExceptionHandler la traduce a un HTTP 404.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}