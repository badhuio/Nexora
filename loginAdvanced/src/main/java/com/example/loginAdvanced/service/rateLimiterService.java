package com.example.loginAdvanced.service;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


@Service
public class rateLimiterService {

    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    public boolean rateLimit(String key){

        Bucket bucket = buckets.computeIfAbsent(key , id -> {

            Bandwidth limit = Bandwidth.builder()
                            .capacity(10)
                            .refillGreedy(10, Duration.ofMinutes(1))
                            .build();

             return Bucket.builder()
                        .addLimit(limit)
                        .build();
        });

        return bucket.tryConsume(1);
    }

}
