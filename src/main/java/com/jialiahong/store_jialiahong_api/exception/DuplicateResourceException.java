package com.jialiahong.store_jialiahong_api.exception;

/**
 * Se lanza cuando se intenta registrar un recurso que viola una
 * restriccion de unicidad de negocio (identificacion o numero de
 * factura ya existentes). El GlobalExceptionHandler la traduce a un HTTP 409.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}