package com.quanta.bom.infrastructure.adapter.out.persistence;

import com.quanta.bom.domain.model.BomItem;
import com.quanta.bom.domain.port.out.BomItemRepositoryPort;
import com.quanta.bom.infrastructure.adapter.out.persistence.mapper.BomItemMapper;
import com.quanta.bom.infrastructure.adapter.out.persistence.repository.BomItemR2dbcRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class BomItemRepositoryAdapter implements BomItemRepositoryPort {

    private final BomItemR2dbcRepository repository;

    public BomItemRepositoryAdapter(BomItemR2dbcRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<BomItem> save(BomItem bomItem) {
        return repository.save(BomItemMapper.toEntity(bomItem))
                .map(BomItemMapper::toDomain);
    }

    @Override
    public Flux<BomItem> findByProductId(Long productId) {
        return repository.findByProductId(productId).map(BomItemMapper::toDomain);
    }
}
