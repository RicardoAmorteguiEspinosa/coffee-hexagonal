package com.coffee.hexagonal.infrastructure.adapters.out.persistence;

import com.coffee.hexagonal.domain.model.OrderStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "coffee_orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String beanType;
    private Integer quantityInGrams;
    private String preparationMethod;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    public OrderEntity() {}

    public OrderEntity(Long id, String beanType, Integer quantityInGrams, String preparationMethod, OrderStatus status) {
        this.id = id;
        this.beanType = beanType;
        this.quantityInGrams = quantityInGrams;
        this.preparationMethod = preparationMethod;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBeanType() { return beanType; }
    public void setBeanType(String beanType) { this.beanType = beanType; }
    public Integer getQuantityInGrams() { return quantityInGrams; }
    public void setQuantityInGrams(Integer quantityInGrams) { this.quantityInGrams = quantityInGrams; }
    public String getPreparationMethod() { return preparationMethod; }
    public void setPreparationMethod(String preparationMethod) { this.preparationMethod = preparationMethod; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}