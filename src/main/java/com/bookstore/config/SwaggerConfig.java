package com.bookstore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI bookstoreOpenAPI() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("Bookstore Management System API")
                                .version("1.0")
                                .description(
                                        "REST API for managing Books, Users and Orders using Spring Boot, JWT and MySQL.")
                                .contact(
                                        new Contact()
                                                .name("Vishwajeet Hiwale")
                                                .email("your-email@gmail.com")));
    }
}