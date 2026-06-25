package com.quanta.bom.infrastructure.adapter.in.web;

import com.quanta.bom.domain.model.Operator;
import com.quanta.bom.domain.port.in.GetOperatorsUseCase;
import com.quanta.bom.infrastructure.adapter.in.web.controller.OperatorController;
import com.quanta.bom.infrastructure.adapter.in.web.exception.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.when;

@WebFluxTest(OperatorController.class)
@Import(GlobalExceptionHandler.class)
class OperatorControllerTest {

    @Autowired
    private OperatorController controller;

    @MockitoBean
    private GetOperatorsUseCase getOperatorsUseCase;

    @Test
    void getOperators_returnsMappedOperators() {
        when(getOperatorsUseCase.getOperators()).thenReturn(Flux.just(
                new Operator(1L, "Leanne Graham", "sincere@april.biz", "1-770-736-8031")));

        StepVerifier.create(controller.getOperators())
                .assertNext(response -> {
                    assert response.id().equals(1L);
                    assert response.name().equals("Leanne Graham");
                    assert response.email().equals("sincere@april.biz");
                })
                .verifyComplete();
    }
}
