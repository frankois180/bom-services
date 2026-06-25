package com.quanta.bom.domain.model;

public record Product(Long id, String name) {

    public Product {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be blank");
        }
    }

    public static Product newProduct(String name) {
        return new Product(null, name.trim());
    }
}
