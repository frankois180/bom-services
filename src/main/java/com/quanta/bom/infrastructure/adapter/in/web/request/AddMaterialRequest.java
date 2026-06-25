package com.quanta.bom.infrastructure.adapter.in.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record AddMaterialRequest(
        @NotBlank String material,
        @NotNull @Positive BigDecimal quantity
) {
}
