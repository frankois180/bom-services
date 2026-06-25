package com.quanta.bom.domain.port.in;

import com.quanta.bom.domain.model.Product;
import reactor.core.publisher.Mono;

public interface CreateProductUseCase {

    Mono<Product> create(String name);
}
