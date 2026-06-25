package com.quanta.bom.infrastructure.adapter.out.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("bom_items")
public record BomItemEntity(
        @Id Long id,
        Long productId,
        String material,
        BigDecimal quantity
) {
}
