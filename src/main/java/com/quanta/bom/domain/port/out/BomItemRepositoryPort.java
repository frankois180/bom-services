package com.quanta.bom.domain.port.out;

import com.quanta.bom.domain.model.BomItem;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BomItemRepositoryPort {

    Mono<BomItem> save(BomItem bomItem);

    Flux<BomItem> findByProductId(Long productId);
}
