package com.coffee.hexagonal.infrastructure.adapters.in.rest;

import com.coffee.hexagonal.application.ports.in.OrderOperationsUseCase;
import com.coffee.hexagonal.domain.model.Order;
import com.coffee.hexagonal.infrastructure.adapters.in.rest.dto.OrderResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final OrderOperationsUseCase useCase;

    public OrderController(OrderOperationsUseCase useCase) { this.useCase = useCase; }

    @PostMapping
    public OrderResponse create(
            @RequestParam String beanType,
            @RequestParam Integer quantityInGrams,
            @RequestParam String preparationMethod
    ) {
        Order order = useCase.processOrder(beanType, quantityInGrams, preparationMethod);
        return OrderResponse.from(order);
    }
}