package com.quanta.bom.domain.port.out;

import com.quanta.bom.domain.model.Product;
import reactor.core.publisher.Mono;

public interface ProductRepositoryPort {

    Mono<Product> save(Product product);

    Mono<Product> findById(Long id);
}
