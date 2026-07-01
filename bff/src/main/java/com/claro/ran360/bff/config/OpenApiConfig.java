package com.claro.ran360.bff.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI ran360OpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("RAN 360 BFF")
                        .description("REST backend-for-frontend for the RAN 360 Angular app")
                        .version("v1"));
    }
}
