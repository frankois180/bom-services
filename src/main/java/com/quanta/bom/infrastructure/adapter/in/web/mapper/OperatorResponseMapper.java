package com.quanta.bom.infrastructure.adapter.in.web.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quanta.bom.domain.model.Operator;
import com.quanta.bom.infrastructure.adapter.in.web.response.OperatorResponse;
import com.quanta.bom.infrastructure.config.jackson.MappingObjectMapperFactory;

public final class OperatorResponseMapper {

    private static final ObjectMapper MAPPER = MappingObjectMapperFactory.get();

    private OperatorResponseMapper() {
    }

    public static OperatorResponse toResponse(Operator operator) {
        return MAPPER.convertValue(operator, OperatorResponse.class);
    }
}
