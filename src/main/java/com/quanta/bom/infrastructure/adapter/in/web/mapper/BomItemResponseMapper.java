package com.quanta.bom.infrastructure.adapter.in.web.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quanta.bom.domain.model.BomItem;
import com.quanta.bom.infrastructure.adapter.in.web.response.BomItemResponse;
import com.quanta.bom.infrastructure.config.jackson.MappingObjectMapperFactory;

public final class BomItemResponseMapper {

    private static final ObjectMapper MAPPER = MappingObjectMapperFactory.get();

    private BomItemResponseMapper() {
    }

    public static BomItemResponse toResponse(BomItem bomItem) {
        return MAPPER.convertValue(bomItem, BomItemResponse.class);
    }
}
