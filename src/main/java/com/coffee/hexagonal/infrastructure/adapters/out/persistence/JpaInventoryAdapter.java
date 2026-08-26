package com.coffee.hexagonal.infrastructure.adapters.out.persistence;

import com.coffee.hexagonal.application.ports.out.InventoryPort;
import com.coffee.hexagonal.domain.model.CoffeeBean;
import com.coffee.hexagonal.infrastructure.mappers.InventoryMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaInventoryAdapter implements InventoryPort {
    private final SpringDataInventoryRepository repository;

    public JpaInventoryAdapter(SpringDataInventoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<CoffeeBean> findByBeanType(String beanType) {
        return repository.findByBeanType(beanType).map(InventoryMapper::toDomain);
    }

    @Override
    public CoffeeBean save(CoffeeBean bean) {
        InventoryEntity entity = InventoryMapper.toEntity(bean);
        return InventoryMapper.toDomain(repository.save(entity));
    }
}