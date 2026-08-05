package com.jialiahong.store_jialiahong_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI storeJiaLiaHongOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Store Jia Lia Hong - API REST")
                        .description("APIs de Gestion de Clientes y Facturacion Electronica " +
                                "para la empresa importadora de insumos medicos Store Jia Lia Hong.")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Ismael García")
                                .email("contacto@jialiahong.com")));
    }
}