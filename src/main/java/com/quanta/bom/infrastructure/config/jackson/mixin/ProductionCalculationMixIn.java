package com.quanta.bom.infrastructure.config.jackson.mixin;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Mapeo infraestructura: {@code productName} (dominio) → {@code product} (API).
 */
public abstract class ProductionCalculationMixIn {

    @JsonProperty("product")
    abstract String productName();
}
