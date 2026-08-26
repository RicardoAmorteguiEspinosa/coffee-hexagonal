package com.coffee.hexagonal.application.usecases;

import com.coffee.hexagonal.application.ports.in.OrderOperationsUseCase;
import com.coffee.hexagonal.application.ports.out.InventoryPort;
import com.coffee.hexagonal.application.ports.out.OrderRepositoryPort;
import com.coffee.hexagonal.domain.model.CoffeeBean;
import com.coffee.hexagonal.domain.model.Order;
import com.coffee.hexagonal.domain.service.InventoryValidator;

public class ProcessCoffeeOrderUseCase implements OrderOperationsUseCase {

    private final InventoryPort inventoryPort;
    private final OrderRepositoryPort orderRepositoryPort;

    public ProcessCoffeeOrderUseCase(InventoryPort inventoryPort, OrderRepositoryPort orderRepositoryPort) {
        this.inventoryPort = inventoryPort;
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order processOrder(String beanType, Integer quantityInGrams, String preparationMethod) {
        Order order = new Order(null, beanType, quantityInGrams, preparationMethod, null);

        CoffeeBean bean = inventoryPort.findByBeanType(beanType).orElse(null);

        // Uso del Domain Service (regla que cruza dos entidades)
        InventoryValidator.validate(order, bean);

        // Uso de lógica de entidad (inmutable: devuelve una instancia nueva)
        CoffeeBean updatedBean = bean.decreaseStock(quantityInGrams);
        inventoryPort.save(updatedBean);

        Order confirmedOrder = order.confirm();
        return orderRepositoryPort.save(confirmedOrder);
    }
}