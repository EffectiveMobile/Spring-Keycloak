package com.example.keycloakdemo.components;

import com.nimbusds.jwt.SignedJWT;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.*;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import static com.example.keycloakdemo.others.ConstantsClass.PROTOCOL_URL;

@Component
@Slf4j
public class MultiTenantJwtAuthManagerResolver implements AuthenticationManagerResolver<HttpServletRequest> {

    private final Map<String, AuthenticationManager> authenticationManagers = new HashMap<>();
    private final Converter<Jwt, AbstractAuthenticationToken> jwtGrantedAuthoritiesConverter;

    @Autowired
    public MultiTenantJwtAuthManagerResolver(@Value("${keycloak.realms}") String[] realms,
                                             Converter<Jwt, AbstractAuthenticationToken> jwtGrantedAuthoritiesConverter) {
        log.info(">>> Configured realms: {}", Arrays.toString(realms));
        this.jwtGrantedAuthoritiesConverter = jwtGrantedAuthoritiesConverter;

        for (String realm : realms) {
            String jwkSetUri = realm + PROTOCOL_URL;
            var decoder = NimbusJwtDecoder.withJwkSetUri(jwkSetUri).build();
            var provider = new JwtAuthenticationProvider(decoder);
            provider.setJwtAuthenticationConverter(jwtGrantedAuthoritiesConverter);
            authenticationManagers.put(realm, new ProviderManager(provider));
        }
    }

    @Override
    public AuthenticationManager resolve(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            log.info(">>> No Bearer token, returning null");
            return null;
        }
        try {
            String token = authHeader.substring(7);
            SignedJWT jwt = SignedJWT.parse(token);
            String issuer = jwt.getJWTClaimsSet().getIssuer();
            log.info(">>> Token issuer: {}", issuer);
            AuthenticationManager manager = authenticationManagers.get(issuer);
            if (manager == null) {
                log.warn(">>> No AuthenticationManager found for issuer {}", issuer);
                // можно здесь бросить ошибку, чтобы не возвращать null
                throw new AuthenticationCredentialsNotFoundException("Unknown issuer: " + issuer);
            }
            log.info(">>> Found AuthenticationManager for issuer {}", issuer);
            return manager;
        } catch (Exception e) {
            log.error(">>> Error parsing JWT", e);
            throw new RuntimeException("Invalid token", e);
        }
    }
}