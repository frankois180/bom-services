package com.quanta.bom.infrastructure.adapter.out.persistence.repository;

import com.quanta.bom.infrastructure.adapter.out.persistence.entity.BomItemEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface BomItemR2dbcRepository extends ReactiveCrudRepository<BomItemEntity, Long> {

    Flux<BomItemEntity> findByProductId(Long productId);
}
