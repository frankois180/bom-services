package com.quanta.bom.domain.model;

import java.math.BigDecimal;

public record BomItem(Long id, Long productId, String material, BigDecimal quantityPerUnit) {

    public BomItem {
        if (productId == null) {
            throw new IllegalArgumentException("Product id must not be null");
        }
        if (material == null || material.isBlank()) {
            throw new IllegalArgumentException("Material must not be blank");
        }
        if (quantityPerUnit == null || quantityPerUnit.signum() <= 0) {
            throw new IllegalArgumentException("Quantity per unit must be positive");
        }
    }

    public static BomItem newItem(Long productId, String material, BigDecimal quantityPerUnit) {
        return new BomItem(null, productId, material.trim(), quantityPerUnit);
    }

    public BigDecimal requiredFor(int productionQuantity) {
        return quantityPerUnit.multiply(BigDecimal.valueOf(productionQuantity));
    }
}
