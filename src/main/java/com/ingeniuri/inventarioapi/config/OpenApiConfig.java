package com.ingeniuri.inventarioapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI inventarioAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión de Inventario")
                        .description("API RESTful para la gestión de productos y categorías de inventario. Desarrollada con Spring Boot 3 y Java 17.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Uriel Rojas")
                                .email("urielr.g.57@gmail.com")
                                .url("https://github.com/IngeniUriDev/inventario-api.git"))
                        .termsOfService("https://swagger.io/terms/")
                        .license(new io.swagger.v3.oas.models.info.License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}