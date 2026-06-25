package com.quanta.bom.infrastructure.adapter.in.web.response;

import java.math.BigDecimal;
import java.util.List;

public record ProductionCalculationResponse(
        String product,
        int quantity,
        List<MaterialRequirementResponse> materials
) {

    public record MaterialRequirementResponse(String material, BigDecimal required) {
    }
}
