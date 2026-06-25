package com.quanta.bom.infrastructure.config.jackson.mixin;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * Mapeo infraestructura: {@code quantityPerUnit} (dominio) ↔ {@code quantity} (persistencia/API).
 * El dominio no conoce Jackson.
 */
public abstract class BomItemMixIn {

    @JsonProperty("quantity")
    @JsonAlias("quantity")
    abstract BigDecimal quantityPerUnit();
}
