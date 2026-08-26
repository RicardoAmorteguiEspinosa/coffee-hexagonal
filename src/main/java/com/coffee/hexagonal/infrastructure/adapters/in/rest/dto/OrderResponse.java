package com.coffee.hexagonal.infrastructure.adapters.in.rest.dto;

import com.coffee.hexagonal.domain.model.Order;
import com.coffee.hexagonal.domain.model.OrderStatus;

public record OrderResponse(Long id, String beanType, Integer quantityInGrams, String preparationMethod, OrderStatus status) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.id(),
                order.beanType(),
                order.quantityInGrams(),
                order.preparationMethod(),
                order.status()
        );
    }
}