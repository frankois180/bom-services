package com.quanta.bom.application.service;

import com.quanta.bom.domain.exception.ProductNotFoundException;
import com.quanta.bom.domain.model.ProductionCalculation;
import com.quanta.bom.domain.port.in.CalculateProductionUseCase;
import com.quanta.bom.domain.port.out.BomItemRepositoryPort;
import com.quanta.bom.domain.port.out.ProductRepositoryPort;
import com.quanta.bom.domain.service.ProductionCalculationService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class ProductionApplicationService implements CalculateProductionUseCase {

    private final ProductRepositoryPort productRepository;
    private final BomItemRepositoryPort bomItemRepository;
    private final ProductionCalculationService calculationService;

    public ProductionApplicationService(
            ProductRepositoryPort productRepository,
            BomItemRepositoryPort bomItemRepository,
            ProductionCalculationService calculationService) {
        this.productRepository = productRepository;
        this.bomItemRepository = bomItemRepository;
        this.calculationService = calculationService;
    }

    @Override
    public Mono<ProductionCalculation> calculate(Long productId, int quantity) {
        if (quantity <= 0) {
            return Mono.error(new IllegalArgumentException("Production quantity must be positive"));
        }

        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(new ProductNotFoundException(productId)))
                .flatMap(product -> bomItemRepository.findByProductId(productId)
                        .collectList()
                        .map(items -> calculationService.calculate(product.name(), quantity, items)));
    }
}
