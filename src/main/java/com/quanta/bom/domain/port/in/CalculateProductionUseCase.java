package com.quanta.bom.domain.port.in;

import com.quanta.bom.domain.model.ProductionCalculation;
import reactor.core.publisher.Mono;

public interface CalculateProductionUseCase {

    Mono<ProductionCalculation> calculate(Long productId, int quantity);
}
