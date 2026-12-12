package com.bulkflow.supply.platform.u202421618.shared.infrastructure.i18n.configuration.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.*;
@Configuration
public class OpenApiConfiguration {
    @Bean public OpenAPI bulkFlowOpenApi() {
        return new OpenAPI().info(new Info().title("BulkFlow Platform API").description("Material silos and dispatch orders").version("1.0"));
    }
}
