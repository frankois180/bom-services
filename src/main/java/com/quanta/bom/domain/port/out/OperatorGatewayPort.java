package com.quanta.bom.domain.port.out;

import com.quanta.bom.domain.model.Operator;
import reactor.core.publisher.Flux;

public interface OperatorGatewayPort {

    Flux<Operator> findAll();
}
