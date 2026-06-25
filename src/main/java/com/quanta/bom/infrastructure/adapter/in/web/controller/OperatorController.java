package com.quanta.bom.infrastructure.adapter.in.web.controller;

import com.quanta.bom.domain.port.in.GetOperatorsUseCase;
import com.quanta.bom.infrastructure.adapter.in.web.response.OperatorResponse;
import com.quanta.bom.infrastructure.adapter.in.web.mapper.OperatorResponseMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/operators")
public class OperatorController {

    private final GetOperatorsUseCase getOperatorsUseCase;

    public OperatorController(GetOperatorsUseCase getOperatorsUseCase) {
        this.getOperatorsUseCase = getOperatorsUseCase;
    }

    @GetMapping
    public Flux<OperatorResponse> getOperators() {
        return getOperatorsUseCase.getOperators().map(OperatorResponseMapper::toResponse);
    }
}
