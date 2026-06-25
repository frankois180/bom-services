package com.quanta.bom.infrastructure.adapter.in.web.controller;

import com.quanta.bom.domain.port.in.CalculateProductionUseCase;
import com.quanta.bom.infrastructure.adapter.in.web.response.ProductionCalculationResponse;
import com.quanta.bom.infrastructure.adapter.in.web.mapper.ProductionCalculationResponseMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/production")
public class ProductionController {

    private final CalculateProductionUseCase calculateProductionUseCase;

    public ProductionController(CalculateProductionUseCase calculateProductionUseCase) {
        this.calculateProductionUseCase = calculateProductionUseCase;
    }

    @GetMapping("/calculate")
    public Mono<ProductionCalculationResponse> calculate(
            @RequestParam Long productId,
            @RequestParam int quantity) {
        return calculateProductionUseCase.calculate(productId, quantity)
                .map(ProductionCalculationResponseMapper::toResponse);
    }
}
