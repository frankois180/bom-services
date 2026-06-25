package com.quanta.bom.infrastructure.adapter.out.persistence.mapper;

import com.quanta.bom.domain.model.BomItem;
import com.quanta.bom.domain.model.Product;
import com.quanta.bom.infrastructure.adapter.out.persistence.entity.BomItemEntity;
import com.quanta.bom.infrastructure.adapter.out.persistence.entity.ProductEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PersistenceMapperTest {

    @Test
    void productMapper_roundTrip() {
        var product = new Product(1L, "Zapato");

        ProductEntity entity = ProductMapper.toEntity(product);
        Product restored = ProductMapper.toDomain(entity);

        assertEquals(product, restored);
    }

    @Test
    void bomItemMapper_mapsQuantityPerUnitToQuantity() {
        var bomItem = new BomItem(1L, 10L, "Cuero", BigDecimal.valueOf(2));

        BomItemEntity entity = BomItemMapper.toEntity(bomItem);
        assertEquals(BigDecimal.valueOf(2), entity.quantity());

        BomItem restored = BomItemMapper.toDomain(entity);
        assertEquals(bomItem, restored);
    }
}
