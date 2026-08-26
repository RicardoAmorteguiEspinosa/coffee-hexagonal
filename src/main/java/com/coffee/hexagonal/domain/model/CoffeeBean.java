package com.coffee.hexagonal.domain.model;

import com.coffee.hexagonal.domain.exception.BusinessException;

public record CoffeeBean(Long id, String beanType, Integer availableGrams) {

    public CoffeeBean {
        if (availableGrams == null || availableGrams < 0) {
            throw new BusinessException("El inventario disponible no puede ser negativo");
        }
    }

    public boolean hasEnoughStock(Integer requestedGrams) {
        return requestedGrams != null && requestedGrams > 0 && availableGrams >= requestedGrams;
    }

    public CoffeeBean decreaseStock(Integer requestedGrams) {
        if (!hasEnoughStock(requestedGrams)) {
            throw new BusinessException("No hay suficiente inventario para descontar");
        }
        return new CoffeeBean(id, beanType, availableGrams - requestedGrams);
    }
}