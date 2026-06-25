package com.quanta.bom.infrastructure.adapter.out.persistence.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quanta.bom.domain.model.BomItem;
import com.quanta.bom.infrastructure.adapter.out.persistence.entity.BomItemEntity;
import com.quanta.bom.infrastructure.config.jackson.MappingObjectMapperFactory;

public final class BomItemMapper {

    private static final ObjectMapper MAPPER = MappingObjectMapperFactory.get();

    private BomItemMapper() {
    }

    public static BomItemEntity toEntity(BomItem bomItem) {
        return MAPPER.convertValue(bomItem, BomItemEntity.class);
    }

    public static BomItem toDomain(BomItemEntity entity) {
        return MAPPER.convertValue(entity, BomItem.class);
    }
}
