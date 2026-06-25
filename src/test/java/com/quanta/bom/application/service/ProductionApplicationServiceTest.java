package com.quanta.bom.application.service;

import com.quanta.bom.domain.exception.ProductNotFoundException;
import com.quanta.bom.domain.model.BomItem;
import com.quanta.bom.domain.model.Product;
import com.quanta.bom.domain.port.out.BomItemRepositoryPort;
import com.quanta.bom.domain.port.out.ProductRepositoryPort;
import com.quanta.bom.domain.service.ProductionCalculationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductionApplicationServiceTest {

    @Mock
    private ProductRepositoryPort productRepository;

    @Mock
    private BomItemRepositoryPort bomItemRepository;

    private ProductionApplicationService service;

    @BeforeEach
    void setUp() {
        service = new ProductionApplicationService(
                productRepository,
                bomItemRepository,
                new ProductionCalculationService());
    }

    @Test
    void calculate_returnsMaterialRequirements() {
        var productId = 1L;
        var product = new Product(productId, "Zapato");
        var bomItems = Flux.just(
                BomItem.newItem(productId, "Cuero", BigDecimal.valueOf(2)),
                BomItem.newItem(productId, "Suela", BigDecimal.ONE),
                BomItem.newItem(productId, "Cordones", BigDecimal.ONE));

        when(productRepository.findById(productId)).thenReturn(Mono.just(product));
        when(bomItemRepository.findByProductId(productId)).thenReturn(bomItems);

        StepVerifier.create(service.calculate(productId, 100))
                .assertNext(result -> {
                    assert result.productName().equals("Zapato");
                    assert result.quantity() == 100;
                    assert result.materials().size() == 3;
                    assert result.materials().get(0).material().equals("Cuero");
                    assert result.materials().get(0).required().compareTo(BigDecimal.valueOf(200)) == 0;
                })
                .verifyComplete();
    }

    @Test
    void calculate_whenProductNotFound_emitsError() {
        when(productRepository.findById(99L)).thenReturn(Mono.empty());

        StepVerifier.create(service.calculate(99L, 10))
                .expectError(ProductNotFoundException.class)
                .verify();
    }

    @Test
    void calculate_whenQuantityInvalid_emitsError() {
        StepVerifier.create(service.calculate(1L, 0))
                .expectError(IllegalArgumentException.class)
                .verify();
    }
}
