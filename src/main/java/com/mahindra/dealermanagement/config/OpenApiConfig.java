package com.mahindra.dealermanagement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Value("${server.port:8080}")
    private String serverPort;

    @Bean
    public OpenAPI customOpenAPI() {
        Server server = new Server()
                .url("http://localhost:" + serverPort + "/api")
                .description("Development Server");

        Contact contact = new Contact()
                .name("Mahindra Dealer Management Team")
                .email("support@mahindra.com")
                .url("https://www.mahindra.com");

        License license = new License()
                .name("Proprietary")
                .url("https://www.mahindra.com/license");

        Info info = new Info()
                .title("Dealer Management System API")
                .version("1.0.0")
                .description("REST API for Mahindra Truck and Bus Dealer Management System")
                .contact(contact)
                .license(license);

        return new OpenAPI()
                .info(info)
                .servers(List.of(server));
    }
}