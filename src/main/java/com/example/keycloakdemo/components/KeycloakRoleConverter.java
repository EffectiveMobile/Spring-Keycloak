package com.example.keycloakdemo.components;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.example.keycloakdemo.others.ConstantsClass.ROLES;

@Component
@Slf4j
public class KeycloakRoleConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        log.info(">>> Converting JWT for subject: " + jwt.getSubject());

        Collection<GrantedAuthority> authorities = new ArrayList<>();

        // Client roles
        Map<String, Object> resourceAccess = jwt.getClaimAsMap("resource_access");
        if (resourceAccess != null) {
            for (Map.Entry<String, Object> mapEntry : resourceAccess.entrySet()) {
                Object value = mapEntry.getValue();
                Map<String, Object> clientId = (Map<String, Object>) value;
                if (clientId != null && clientId.containsKey(ROLES)) {
                    List<String> roles = (List<String>) clientId.get(ROLES);
                    authorities.addAll(roles.stream()
                            .map(role -> {

                                        /*String cleanRole = role.replaceAll("^.*_", "");*/
                                        return new SimpleGrantedAuthority("ROLE_" + role);
                                    }
                            )
                            .toList());
                }
            }
        }
        return new JwtAuthenticationToken(jwt, authorities);
    }
}