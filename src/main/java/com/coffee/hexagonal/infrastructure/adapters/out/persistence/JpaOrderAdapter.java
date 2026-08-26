package com.coffee.hexagonal.infrastructure.adapters.out.persistence;

import com.coffee.hexagonal.application.ports.out.OrderRepositoryPort;
import com.coffee.hexagonal.domain.model.Order;
import com.coffee.hexagonal.infrastructure.mappers.OrderMapper;
import org.springframework.stereotype.Component;

@Component
public class JpaOrderAdapter implements OrderRepositoryPort {
    private final SpringDataOrderRepository repository;

    public JpaOrderAdapter(SpringDataOrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public Order save(Order order) {
        OrderEntity entity = OrderMapper.toEntity(order);
        return OrderMapper.toDomain(repository.save(entity));
    }
}