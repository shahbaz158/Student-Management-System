package com.hcl.poc.sms.marks.config;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import redis.embedded.RedisServer;

import java.io.IOException;

@Configuration
public class EmbeddedRedisConfig {

    private RedisServer redisServer;

    @Bean
    public RedisServer redisServer() throws IOException {
        redisServer = new RedisServer(6379);
        redisServer.start();
        System.out.println("Embedded Redis Started on Port 6379");
        return redisServer;
    }

    @PreDestroy
    public void stopRedis(){
        if(redisServer != null) {
            redisServer.stop();
            System.out.println("Embedded Redis Stopped");
        }
    }
}
