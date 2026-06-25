package com.quanta.bom.application.config;

import com.quanta.bom.domain.service.ProductionCalculationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainServiceConfig {

    @Bean
    ProductionCalculationService productionCalculationService() {
        return new ProductionCalculationService();
    }
}
