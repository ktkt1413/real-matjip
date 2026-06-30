package com.realmatjip.backoffice.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI realMatjipBackofficeOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Real Matjip Backoffice API")
                        .description("리얼 맛집 백오피스 서비스 API 문서")
                        .version("v1.0.0"));
    }
}
