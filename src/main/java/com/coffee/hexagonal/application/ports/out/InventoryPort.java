package com.coffee.hexagonal.application.ports.out;

import com.coffee.hexagonal.domain.model.CoffeeBean;
import java.util.Optional;

public interface InventoryPort {
    Optional<CoffeeBean> findByBeanType(String beanType);
    CoffeeBean save(CoffeeBean bean);
}