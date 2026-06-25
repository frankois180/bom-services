package com.quanta.bom.application.service;

import com.quanta.bom.domain.model.Product;
import com.quanta.bom.domain.port.in.CreateProductUseCase;
import com.quanta.bom.domain.port.out.ProductRepositoryPort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class ProductApplicationService implements CreateProductUseCase {

    private final ProductRepositoryPort productRepository;

    public ProductApplicationService(ProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Mono<Product> create(String name) {
        return productRepository.save(Product.newProduct(name));
    }
}
