package com.coffee.hexagonal.infrastructure.adapters.out.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "coffee_beans")
public class InventoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String beanType;
    private Integer availableGrams;

    public InventoryEntity() {}

    public InventoryEntity(Long id, String beanType, Integer availableGrams) {
        this.id = id;
        this.beanType = beanType;
        this.availableGrams = availableGrams;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBeanType() { return beanType; }
    public void setBeanType(String beanType) { this.beanType = beanType; }
    public Integer getAvailableGrams() { return availableGrams; }
    public void setAvailableGrams(Integer availableGrams) { this.availableGrams = availableGrams; }
}