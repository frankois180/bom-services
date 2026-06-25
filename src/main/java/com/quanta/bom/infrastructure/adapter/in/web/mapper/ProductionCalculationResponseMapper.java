package com.quanta.bom.infrastructure.adapter.in.web.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quanta.bom.domain.model.ProductionCalculation;
import com.quanta.bom.infrastructure.adapter.in.web.response.ProductionCalculationResponse;
import com.quanta.bom.infrastructure.config.jackson.MappingObjectMapperFactory;

public final class ProductionCalculationResponseMapper {

    private static final ObjectMapper MAPPER = MappingObjectMapperFactory.get();

    private ProductionCalculationResponseMapper() {
    }

    public static ProductionCalculationResponse toResponse(ProductionCalculation calculation) {
        return MAPPER.convertValue(calculation, ProductionCalculationResponse.class);
    }
}
