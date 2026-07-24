package com.doxabeta.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures the OpenAPI/Swagger documentation that springdoc-openapi
 * auto-generates from the controllers and DTOs (see pom.xml's
 * springdoc-openapi-starter-webmvc-ui dependency and application.yml's
 * springdoc.* properties for the URLs it's served at).
 *
 * Without this class, Swagger UI still works — springdoc builds a default
 * spec from the code with no configuration needed. What this class adds:
 *
 *  1. Readable title/description/version at the top of the docs page,
 *     instead of springdoc's generic default.
 *  2. A registered "basicAuth" security scheme, which makes Swagger UI show
 *     a padlock icon next to every endpoint and an "Authorize" button at the
 *     top of the page. Click it once, enter one of the demo usernames/
 *     passwords (see README.md's Demo Users table), and every "Try it out"
 *     request from then on automatically includes the right
 *     "Authorization: Basic ..." header — no manual header-building needed.
 *
 * This is purely documentation metadata; it has no effect on the actual
 * security rules enforced by {@link SecurityConfig}, and Swagger UI itself
 * is reachable without logging in (see the permitAll rules there for
 * /swagger-ui/** and /v3/api-docs/**).
 */
@Configuration
public class OpenApiConfig {

    /**
     * The name used to reference the security scheme below. Must match
     * between addSecurityItem(...) and addSecuritySchemes(...) — this string
     * is just an internal label, not something a caller sends anywhere.
     */
    private static final String BASIC_AUTH_SCHEME_NAME = "basicAuth";

    @Bean
    public OpenAPI doxabetaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Doxabeta Management System API")
                        .description("REST API for managing students, mentors, cohorts, daily hours, "
                                + "reviews, and assignments. All /api/** endpoints require HTTP Basic "
                                + "auth — click Authorize below and use one of the demo accounts "
                                + "(admin/admin123, mentor/mentor123, student/student123) to try requests "
                                + "directly from this page. See the project README for the full access-control table.")
                        .version("v0.0.1")
                        .contact(new Contact().name("Doxabeta Cloud Academy")))
                // Applies the basicAuth requirement to every operation in the
                // spec by default, so the padlock icon shows up everywhere
                // without needing to annotate each controller method individually.
                .addSecurityItem(new SecurityRequirement().addList(BASIC_AUTH_SCHEME_NAME))
                .components(new Components()
                        .addSecuritySchemes(BASIC_AUTH_SCHEME_NAME,
                                new SecurityScheme()
                                        .name(BASIC_AUTH_SCHEME_NAME)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("basic")));
    }
}
