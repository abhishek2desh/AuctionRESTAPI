package com.webapi.restapi.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Auction App API - v1")
                        .version("1.0")
                        .description("This is a real-time auction platform API. " +
                                "Users can list items, create auctions, and place bids.")
                        .termsOfService("Use this API responsibly")
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")));
    }
}
