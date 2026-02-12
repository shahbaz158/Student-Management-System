package com.hcl.poc.sms.auth.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.util.Date;

@Service
public class JWTService {

    @Value("${jwt.algorithm.key}")
    private String algorithmKey;

    @Value("${jwt.issuer}")
    private String issuer;

    @Value("${jwt.expiry.duration}")
    private int expiry;


    private Algorithm algorithm;

    @PostConstruct
    public void postConstruct() throws UnsupportedEncodingException {
         algorithm = Algorithm. HMAC256(algorithmKey);
    }

    public String generateToken(String username, String role){
       return JWT.create()
                .withClaim("role", role).withSubject(username)
                .withExpiresAt(new Date(System.currentTimeMillis() + expiry))
                .withIssuer(issuer)
                .sign(algorithm);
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
