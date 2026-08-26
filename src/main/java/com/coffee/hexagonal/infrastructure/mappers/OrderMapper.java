package com.coffee.hexagonal.infrastructure.mappers;

import com.coffee.hexagonal.domain.model.Order;
import com.coffee.hexagonal.infrastructure.adapters.out.persistence.OrderEntity;

public class OrderMapper {
    public static Order toDomain(OrderEntity entity) {
        return new Order(entity.getId(), entity.getBeanType(), entity.getQuantityInGrams(), entity.getPreparationMethod(), entity.getStatus());
    }
    public static OrderEntity toEntity(Order domain) {
        return new OrderEntity(domain.id(), domain.beanType(), domain.quantityInGrams(), domain.preparationMethod(), domain.status());
    }
}