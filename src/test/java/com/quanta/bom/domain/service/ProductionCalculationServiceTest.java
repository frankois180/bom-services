package com.quanta.bom.domain.service;

import com.quanta.bom.domain.model.BomItem;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductionCalculationServiceTest {

    private final ProductionCalculationService service = new ProductionCalculationService();

    @Test
    void calculate_multipliesQuantityPerUnitByProductionQuantity() {
        var items = List.of(
                BomItem.newItem(1L, "Cuero", BigDecimal.valueOf(2)),
                BomItem.newItem(1L, "Suela", BigDecimal.ONE));

        var result = service.calculate("Zapato", 50, items);

        assertEquals("Zapato", result.productName());
        assertEquals(50, result.quantity());
        assertEquals(2, result.materials().size());
        assertEquals(0, result.materials().get(0).required().compareTo(BigDecimal.valueOf(100)));
        assertEquals(0, result.materials().get(1).required().compareTo(BigDecimal.valueOf(50)));
    }
}
