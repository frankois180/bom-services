package com.quanta.bom.infrastructure.adapter.out.external.adapter;

import com.quanta.bom.domain.exception.ExternalServiceException;
import com.quanta.bom.domain.model.Operator;
import com.quanta.bom.domain.port.out.OperatorGatewayPort;
import com.quanta.bom.infrastructure.adapter.out.external.dto.JsonPlaceholderUser;
import com.quanta.bom.infrastructure.adapter.out.external.mapper.OperatorMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;

import java.time.Duration;

@Component
public class JsonPlaceholderOperatorAdapter implements OperatorGatewayPort {

    private static final Logger log = LoggerFactory.getLogger(JsonPlaceholderOperatorAdapter.class);
    private static final String USERS_PATH = "/users";

    private final WebClient webClient;
    private final Duration timeout;

    public JsonPlaceholderOperatorAdapter(
            @Qualifier("jsonPlaceholderWebClient") WebClient webClient,
            Duration jsonPlaceholderTimeout) {
        this.webClient = webClient;
        this.timeout = jsonPlaceholderTimeout;
    }

    @Override
    public Flux<Operator> findAll() {
        return webClient.get()
                .uri(USERS_PATH)
                .retrieve()
                .bodyToFlux(JsonPlaceholderUser.class)
                .timeout(timeout)
                .map(OperatorMapper::toDomain)
                .onErrorMap(WebClientResponseException.class, ex -> {
                    log.error("External API returned error status {}", ex.getStatusCode(), ex);
                    return new ExternalServiceException("Operator service unavailable", ex);
                })
                .onErrorMap(ex -> !(ex instanceof ExternalServiceException), ex -> {
                    log.error("Failed to fetch operators from external API", ex);
                    return new ExternalServiceException("Operator service unavailable", ex);
                });
    }
}
