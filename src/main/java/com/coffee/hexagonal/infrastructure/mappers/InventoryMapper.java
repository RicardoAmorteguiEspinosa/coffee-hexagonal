package com.coffee.hexagonal.infrastructure.mappers;

import com.coffee.hexagonal.domain.model.CoffeeBean;
import com.coffee.hexagonal.infrastructure.adapters.out.persistence.InventoryEntity;

public class InventoryMapper {
    public static CoffeeBean toDomain(InventoryEntity entity) {
        return new CoffeeBean(entity.getId(), entity.getBeanType(), entity.getAvailableGrams());
    }
    public static InventoryEntity toEntity(CoffeeBean domain) {
        return new InventoryEntity(domain.id(), domain.beanType(), domain.availableGrams());
    }
}