package com.quanta.bom.infrastructure.config.jackson;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.quanta.bom.domain.model.BomItem;
import com.quanta.bom.domain.model.ProductionCalculation;
import com.quanta.bom.infrastructure.config.jackson.mixin.BomItemMixIn;
import com.quanta.bom.infrastructure.config.jackson.mixin.ProductionCalculationMixIn;

public final class MappingObjectMapperFactory {

    private static final ObjectMapper INSTANCE = build();

    private MappingObjectMapperFactory() {
    }

    public static ObjectMapper get() {
        return INSTANCE;
    }

    private static ObjectMapper build() {
        var mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.addMixIn(BomItem.class, BomItemMixIn.class);
        mapper.addMixIn(ProductionCalculation.class, ProductionCalculationMixIn.class);
        return mapper;
    }
}
