package com.quanta.bom.application.service;

import com.quanta.bom.domain.exception.ProductNotFoundException;
import com.quanta.bom.domain.model.BomItem;
import com.quanta.bom.domain.port.in.AddMaterialUseCase;
import com.quanta.bom.domain.port.out.BomItemRepositoryPort;
import com.quanta.bom.domain.port.out.ProductRepositoryPort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
public class BomApplicationService implements AddMaterialUseCase {

    private final ProductRepositoryPort productRepository;
    private final BomItemRepositoryPort bomItemRepository;

    public BomApplicationService(
            ProductRepositoryPort productRepository,
            BomItemRepositoryPort bomItemRepository) {
        this.productRepository = productRepository;
        this.bomItemRepository = bomItemRepository;
    }

    @Override
    public Mono<BomItem> addMaterial(Long productId, String material, BigDecimal quantity) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(new ProductNotFoundException(productId)))
                .then(bomItemRepository.save(BomItem.newItem(productId, material, quantity)));
    }
}
