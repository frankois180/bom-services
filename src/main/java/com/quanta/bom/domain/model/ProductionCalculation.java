package com.quanta.bom.domain.model;

import java.util.List;

public record ProductionCalculation(
        String productName,
        int quantity,
        List<MaterialRequirement> materials
) {

    public record MaterialRequirement(String material, java.math.BigDecimal required) {
    }
}
