package com.hcl.poc.sms.marks.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;
import java.util.HashMap;


@Configuration
public class RedisConfig {
	 @Bean
	    @Primary
	    public CacheManager redisCacheManager(RedisConnectionFactory connectionFactory) {

	        HashMap<String, RedisCacheConfiguration> cacheConfigurations = new HashMap<>();

	        RedisCacheConfiguration oneMinutesCache = RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofMinutes(1)).serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        RedisCacheConfiguration fiveMinutesCache = RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofMinutes(5)).serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        RedisCacheConfiguration fifteenMinutesCache = RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofMinutes(15)).serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        RedisCacheConfiguration thirtyMinutesCache = RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofMinutes(30)).serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        RedisCacheConfiguration oneDaysCache = RedisCacheConfiguration.defaultCacheConfig().entryTtl(Duration.ofDays(1))
	                .serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        RedisCacheConfiguration sevenDaysCache = RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofDays(7)).serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        RedisCacheConfiguration fifteenDaysCache = RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofDays(15)).serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        RedisCacheConfiguration oneMonthsCache = RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofDays(30)).serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        RedisCacheConfiguration sixMonthsCache = RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofDays(180)).serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        RedisCacheConfiguration oneYearsCache = RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofDays(360)).serializeValuesWith(RedisSerializationContext.SerializationPair
	                        .fromSerializer(new GenericJackson2JsonRedisSerializer()));

	        cacheConfigurations.put("oneMinutesCache", oneMinutesCache);
	        cacheConfigurations.put("fiveMinutesCache", fiveMinutesCache);
	        cacheConfigurations.put("fifteenMinutesCache", fifteenMinutesCache);
	        cacheConfigurations.put("thirtyMinutesCache", thirtyMinutesCache);
	        cacheConfigurations.put("oneDaysCache", oneDaysCache);
	        cacheConfigurations.put("sevenDaysCache", sevenDaysCache);
	        cacheConfigurations.put("fifteenDaysCache", fifteenDaysCache);
	        cacheConfigurations.put("oneMonthsCache", oneMonthsCache);
	        cacheConfigurations.put("sixMonthsCache", sixMonthsCache);
	        cacheConfigurations.put("oneYearsCache", oneYearsCache);

	        return RedisCacheManager.builder(connectionFactory).cacheDefaults(RedisCacheConfiguration.defaultCacheConfig())
	                .withInitialCacheConfigurations(cacheConfigurations).build();
	    }

	    @Bean    //to interact to redis server 
	    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
	        RedisTemplate<String, Object> template = new RedisTemplate<>();
	        template.setConnectionFactory(connectionFactory);

	        Jackson2JsonRedisSerializer<Object> serializer = new Jackson2JsonRedisSerializer<>(Object.class);

	        ObjectMapper objectMapper = new ObjectMapper();
	        objectMapper.activateDefaultTyping(LaissezFaireSubTypeValidator.instance, ObjectMapper.DefaultTyping.NON_FINAL);

	        serializer.setObjectMapper(objectMapper);

	        template.setValueSerializer(serializer);
	        template.setKeySerializer(new StringRedisSerializer());

	        template.afterPropertiesSet();
	        return template;
	    }
}
