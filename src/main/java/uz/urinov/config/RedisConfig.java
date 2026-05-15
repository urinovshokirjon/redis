package uz.urinov.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

@Configuration
@EnableCaching
public class RedisConfig {

    // ========== ESKI CONFIG (eskirgan, ishlamaydi — faqat o'rganish uchun qoldirilgan) ==========
    // @Bean yo'q, shuning uchun Spring buni bean sifatida ko'rmaydi
    @Bean
    public CacheManager cacheManagerOld(RedisConnectionFactory factory) {
       ObjectMapper mapper = new ObjectMapper();
       mapper.registerModule(new JavaTimeModule());
       mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

       mapper.activateDefaultTyping(
               LaissezFaireSubTypeValidator.instance,
               ObjectMapper.DefaultTyping.NON_FINAL
       );

       GenericJackson2JsonRedisSerializer serializer = new GenericJackson2JsonRedisSerializer(mapper);

       RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
               .entryTtl(Duration.ofMinutes(10))
               .serializeKeysWith(
                       RedisSerializationContext.SerializationPair.fromSerializer(
                               new StringRedisSerializer()
                       )
               )
               .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(serializer));

    return RedisCacheManager.builder(factory)
            .cacheDefaults(config)
            .build();

    }


    // ========== YANGI CONFIG (Spring Boot 4.0 / Jackson 3) ==========
//    @Bean
//    public CacheManager cacheManager(RedisConnectionFactory factory) {
//        GenericJacksonJsonRedisSerializer serializer = new GenericJacksonJsonRedisSerializer(
//                JsonMapper.builder().build()
//        );
//
//        RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
//                .entryTtl(Duration.ofMinutes(10))
//                .serializeKeysWith(
//                        RedisSerializationContext.SerializationPair.fromSerializer(
//                                new StringRedisSerializer()
//                        )
//                )
//                .serializeValuesWith(
//                        RedisSerializationContext.SerializationPair.fromSerializer(serializer)
//                );
//
//        return RedisCacheManager.builder(factory)
//                .cacheDefaults(config)
//                .build();
//    }
}
