package com.quanta.bom.infrastructure.adapter.out.persistence.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quanta.bom.domain.model.Product;
import com.quanta.bom.infrastructure.adapter.out.persistence.entity.ProductEntity;
import com.quanta.bom.infrastructure.config.jackson.MappingObjectMapperFactory;

public final class ProductMapper {

    private static final ObjectMapper MAPPER = MappingObjectMapperFactory.get();

    private ProductMapper() {
    }

    public static ProductEntity toEntity(Product product) {
        return MAPPER.convertValue(product, ProductEntity.class);
    }

    public static Product toDomain(ProductEntity entity) {
        return MAPPER.convertValue(entity, Product.class);
    }
}
