package com.quanta.bom.domain.port.in;

import com.quanta.bom.domain.model.Operator;
import reactor.core.publisher.Flux;

public interface GetOperatorsUseCase {

    Flux<Operator> getOperators();
}
