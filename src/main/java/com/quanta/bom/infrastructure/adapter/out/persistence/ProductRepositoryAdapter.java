package com.quanta.bom.infrastructure.adapter.out.persistence;

import com.quanta.bom.domain.model.Product;
import com.quanta.bom.domain.port.out.ProductRepositoryPort;
import com.quanta.bom.infrastructure.adapter.out.persistence.mapper.ProductMapper;
import com.quanta.bom.infrastructure.adapter.out.persistence.repository.ProductR2dbcRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final ProductR2dbcRepository repository;

    public ProductRepositoryAdapter(ProductR2dbcRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Product> save(Product product) {
        return repository.save(ProductMapper.toEntity(product))
                .map(ProductMapper::toDomain);
    }

    @Override
    public Mono<Product> findById(Long id) {
        return repository.findById(id).map(ProductMapper::toDomain);
    }
}
