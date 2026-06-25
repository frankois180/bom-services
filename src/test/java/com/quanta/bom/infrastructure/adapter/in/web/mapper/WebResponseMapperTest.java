package com.quanta.bom.infrastructure.adapter.in.web.mapper;

import com.quanta.bom.domain.model.BomItem;
import com.quanta.bom.domain.model.ProductionCalculation;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WebResponseMapperTest {

    @Test
    void bomItemResponseMapper_mapsQuantityPerUnitToQuantity() {
        var response = BomItemResponseMapper.toResponse(
                new BomItem(1L, 10L, "Cuero", BigDecimal.valueOf(2)));

        assertEquals(BigDecimal.valueOf(2), response.quantity());
        assertEquals("Cuero", response.material());
    }

    @Test
    void productionCalculationResponseMapper_mapsProductNameToProduct() {
        var calculation = new ProductionCalculation(
                "Zapato",
                100,
                List.of(new ProductionCalculation.MaterialRequirement("Cuero", BigDecimal.valueOf(200))));

        var response = ProductionCalculationResponseMapper.toResponse(calculation);

        assertEquals("Zapato", response.product());
        assertEquals(100, response.quantity());
        assertEquals(1, response.materials().size());
        assertEquals(BigDecimal.valueOf(200), response.materials().getFirst().required());
    }
}
