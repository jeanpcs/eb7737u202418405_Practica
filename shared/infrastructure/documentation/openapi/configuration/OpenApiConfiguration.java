package com.southerncoppercorp.platform.u202418405.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI general configuration.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Configuration
public class OpenApiConfiguration {

    /**
     * Builds the OpenAPI definition.
     *
     * @return the {@link OpenAPI} bean
     */
    @Bean
    public OpenAPI minetrackOpenApi() {
        return new OpenAPI().info(new Info()
                .title("MineTrack Platform API")
                .description("RESTful API for equipment monitoring - Southern Copper Corporation")
                .version("v1.0.0")
                .contact(new Contact().name("Jean Pierre Condor Sandoval").url("https://github.com/jeanpcs")));
    }
}