package com.quanta.bom.infrastructure.adapter.in.web.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quanta.bom.domain.model.Product;
import com.quanta.bom.infrastructure.adapter.in.web.response.ProductResponse;
import com.quanta.bom.infrastructure.config.jackson.MappingObjectMapperFactory;

public final class ProductResponseMapper {

    private static final ObjectMapper MAPPER = MappingObjectMapperFactory.get();

    private ProductResponseMapper() {
    }

    public static ProductResponse toResponse(Product product) {
        return MAPPER.convertValue(product, ProductResponse.class);
    }
}
