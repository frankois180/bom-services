package com.quanta.bom.infrastructure.adapter.out.external.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quanta.bom.domain.model.Operator;
import com.quanta.bom.infrastructure.adapter.out.external.dto.JsonPlaceholderUser;
import com.quanta.bom.infrastructure.config.jackson.MappingObjectMapperFactory;

public final class OperatorMapper {

    private static final ObjectMapper MAPPER = MappingObjectMapperFactory.get();

    private OperatorMapper() {
    }

    public static Operator toDomain(JsonPlaceholderUser user) {
        return MAPPER.convertValue(user, Operator.class);
    }
}
