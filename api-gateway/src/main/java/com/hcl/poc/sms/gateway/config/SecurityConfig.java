package com.hcl.poc.sms.gateway.config;

import com.hcl.poc.sms.gateway.filter.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) throws Exception {
       return http.csrf().disable()
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers("/api/auth/**").permitAll()
                        .pathMatchers("/api/students/roll-number/**").permitAll()
                        .pathMatchers("/api/students").hasAnyRole("USER","TEACHER","ADMIN")
                        .pathMatchers("/api/students/**").hasAnyRole("USER","TEACHER","ADMIN")
                        .pathMatchers("/api/marks/**").hasAnyRole("USER","TEACHER","ADMIN")
                        .pathMatchers("/api/report/**").hasAnyRole("USER","TEACHER","ADMIN")
                        .anyExchange().authenticated())
                .addFilterAt(jwtFilter, SecurityWebFiltersOrder.AUTHENTICATION)
                .build();
    }
}
