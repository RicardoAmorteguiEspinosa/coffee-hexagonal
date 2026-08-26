package com.coffee.hexagonal.application.ports.out;

import com.coffee.hexagonal.domain.model.Order;

public interface OrderRepositoryPort {
    Order save(Order order);
}
