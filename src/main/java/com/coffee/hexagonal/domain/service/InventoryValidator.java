package com.coffee.hexagonal.domain.service;

import com.coffee.hexagonal.domain.exception.BeanNotFoundException;
import com.coffee.hexagonal.domain.exception.InsufficientInventoryException;
import com.coffee.hexagonal.domain.model.CoffeeBean;
import com.coffee.hexagonal.domain.model.Order;
import lombok.experimental.UtilityClass;

@UtilityClass
public class InventoryValidator {

    public static void validate(Order order, CoffeeBean bean) {
        if (bean == null) {
            throw new BeanNotFoundException(order.beanType());
        }

        if (!bean.hasEnoughStock(order.quantityInGrams())) {
            throw new InsufficientInventoryException(
                    order.beanType(),
                    order.quantityInGrams(),
                    bean.availableGrams()
            );
        }
    }
}