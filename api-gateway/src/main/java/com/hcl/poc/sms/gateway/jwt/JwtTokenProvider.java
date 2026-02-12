package com.hcl.poc.sms.gateway.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.UnsupportedEncodingException;

@Component
public class JwtTokenProvider  {

    @Value("${jwt.algorithm.key}")
    private String algorithmKey;

    @Value("${jwt.issuer}")
    private String issuer;

    private Algorithm algorithm;

    @PostConstruct
    public void postConstruct() throws UnsupportedEncodingException {
         algorithm = Algorithm. HMAC256(algorithmKey);
    }

    public
    DecodedJWT getDecodedJWT(String token){
        return JWT.
                require(algorithm)
                .withIssuer(issuer)
                .build()
                .verify(token);
    }
    public String getUsername(String token){
        return getDecodedJWT(token).getSubject();
    }

    public String getUserRole(String token){
        return getDecodedJWT(token).getClaim("role").asString();
    }
}
