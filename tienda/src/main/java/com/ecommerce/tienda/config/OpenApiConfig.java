package com.ecommerce.tienda.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI tiendaOpenAPI() {
        return new OpenAPI().info(
            new Info()
                .title("Tienda Ecommerce API")
                .description("Documentación de los endpoints del backend de la tienda")
                .version("1.0.0")
        );
    }
}
