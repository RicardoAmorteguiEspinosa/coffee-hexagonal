package com.coffee.hexagonal.domain.exception;

public class InsufficientInventoryException extends BusinessException {

    public InsufficientInventoryException(String beanType, Integer requestedGrams, Integer availableGrams) {
        super(
                "Inventario insuficiente para el grano: " + beanType
                        + ". Solicitado: " + requestedGrams + "g"
                        + ". Disponible: " + availableGrams + "g."
        );
    }
}