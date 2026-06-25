package com.quanta.bom.domain.port.in;

import com.quanta.bom.domain.model.BomItem;
import reactor.core.publisher.Mono;

public interface AddMaterialUseCase {

    Mono<BomItem> addMaterial(Long productId, String material, java.math.BigDecimal quantity);
}
