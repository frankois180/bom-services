package com.quanta.bom.application.service;

import com.quanta.bom.domain.model.Operator;
import com.quanta.bom.domain.port.in.GetOperatorsUseCase;
import com.quanta.bom.domain.port.out.OperatorGatewayPort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class OperatorApplicationService implements GetOperatorsUseCase {

    private final OperatorGatewayPort operatorGateway;

    public OperatorApplicationService(OperatorGatewayPort operatorGateway) {
        this.operatorGateway = operatorGateway;
    }

    @Override
    public Flux<Operator> getOperators() {
        return operatorGateway.findAll();
    }
}
