package com.example.security.security;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.*;

import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Security Demo API", version = "1.0"))
@SecurityScheme(name = "keycloak", type = SecuritySchemeType.OAUTH2, in = SecuritySchemeIn.HEADER, bearerFormat = "JWT", scheme = "bearer", flows = @OAuthFlows(authorizationCode = @OAuthFlow(authorizationUrl = "http://localhost:8081/realms/oauth2-demo-realm/protocol/openid-connect/auth", tokenUrl = "http://localhost:8081/realms/oauth2-demo-realm/protocol/openid-connect/token", scopes = {
        @OAuthScope(name = "openid", description = "OpenID Connect scope"),
        @OAuthScope(name = "profile", description = "Profile information"),
        @OAuthScope(name = "email", description = "Email address")
})))
public class SwaggerConfig {
}
