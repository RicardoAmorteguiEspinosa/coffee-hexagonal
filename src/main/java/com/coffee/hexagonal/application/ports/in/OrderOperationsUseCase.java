package com.coffee.hexagonal.application.ports.in;

import com.coffee.hexagonal.domain.model.Order;

public interface OrderOperationsUseCase {
    Order processOrder(String beanType, Integer quantityInGrams, String preparationMethod);
}