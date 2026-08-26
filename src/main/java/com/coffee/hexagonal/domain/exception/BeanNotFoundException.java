package com.coffee.hexagonal.domain.exception;

public class BeanNotFoundException extends BusinessException {

    public BeanNotFoundException(String beanType) {
        super("No existe el grano de café solicitado: " + beanType);
    }
}