package com.hcl.poc.sms.auth.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;

@Configuration
public class SecurityConfig{
    private JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter){
        this.jwtFilter = jwtFilter;
    }
    @Bean
    public SecurityFilterChain securityFilterChain(

            HttpSecurity http
    ) throws Exception {
        http.csrf().disable().cors().disable();
        http.addFilterBefore(jwtFilter, AuthorizationFilter.class);
       // http.authorizeHttpRequests().anyRequest().permitAll();
        http.authorizeHttpRequests()
                .requestMatchers("/api/auth/login","/api/auth/sign-up","/api/auth/teacher/sing-up")
                .permitAll()
               // .requestMatchers("Here we should provide the Add or update the marks API")
               // .hasAnyRole("TEACHER","ADMIN")
                .anyRequest().authenticated();
        return http.build();
    }
}
