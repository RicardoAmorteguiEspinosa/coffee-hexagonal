package com.coffee.hexagonal.domain.model;

import com.coffee.hexagonal.domain.exception.BusinessException;

public record Order(Long id, String beanType, Integer quantityInGrams, String preparationMethod, OrderStatus status) {

    public Order {
        if (beanType == null || beanType.isBlank()) {
            throw new BusinessException("El tipo de grano es obligatorio");
        }
        if (quantityInGrams == null || quantityInGrams <= 0) {
            throw new BusinessException("La cantidad en gramos debe ser mayor a cero");
        }
        if (preparationMethod == null || preparationMethod.isBlank()) {
            throw new BusinessException("El método de preparación es obligatorio");
        }
    }

    public Order confirm() {
        return new Order(id, beanType, quantityInGrams, preparationMethod, OrderStatus.CONFIRMED);
    }

    public Order reject() {
        return new Order(id, beanType, quantityInGrams, preparationMethod, OrderStatus.REJECTED);
    }
}