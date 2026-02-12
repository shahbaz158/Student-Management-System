package com.hcl.poc.sms.gateway.filter;

import com.auth0.jwt.exceptions.JWTVerificationException;
import com.hcl.poc.sms.gateway.jwt.JwtTokenProvider;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtFilter implements WebFilter {
    private final JwtTokenProvider jwtTokenProvider;

    public JwtFilter(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String path = exchange.getRequest().getPath().toString();
        if(path.startsWith("/api/auth")){
            return chain.filter(exchange);
        }

        String token = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (token != null && token.startsWith("Bearer ")) {
            try {
                String jwtToken = token.substring(7);

                String userName = jwtTokenProvider.getUsername(jwtToken);
                String roles = jwtTokenProvider.getUserRole(jwtToken);

                List<SimpleGrantedAuthority> authorities = roles != null
                        ? List.of(roles).stream()
                        .map(role -> new SimpleGrantedAuthority(role))
                        .collect(Collectors.toList())
                        : List.of();

                UsernamePasswordAuthenticationToken
                        userToken = new UsernamePasswordAuthenticationToken(userName, null, authorities);

                SecurityContext securityContext = new SecurityContextImpl(userToken);
                return chain.filter(exchange).contextWrite(ReactiveSecurityContextHolder.withSecurityContext(
                        Mono.just(securityContext)
                ));
            }catch (JWTVerificationException ex){
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                DataBufferFactory bufferFactory = exchange.getResponse().bufferFactory();
                DataBuffer buffer = bufferFactory.wrap(("Invalid JWT token: "+ ex.getMessage()).getBytes(StandardCharsets.UTF_8));
                return exchange.getResponse().writeWith(Mono.just(buffer));
            }
        }else{
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            DataBufferFactory bufferFactory = exchange.getResponse().bufferFactory();
            DataBuffer buffer = bufferFactory.wrap("JWT token is missing".getBytes(StandardCharsets.UTF_8));
            return exchange.getResponse().writeWith(Mono.just(buffer));
        }
    }
}
