package com.quanta.bom.domain.service;

import com.quanta.bom.domain.model.BomItem;
import com.quanta.bom.domain.model.ProductionCalculation;
import com.quanta.bom.domain.model.ProductionCalculation.MaterialRequirement;

import java.util.List;

public final class ProductionCalculationService {

    public ProductionCalculation calculate(String productName, int quantity, List<BomItem> bomItems) {
        var materials = bomItems.stream()
                .map(item -> new MaterialRequirement(item.material(), item.requiredFor(quantity)))
                .toList();

        return new ProductionCalculation(productName, quantity, materials);
    }
}
