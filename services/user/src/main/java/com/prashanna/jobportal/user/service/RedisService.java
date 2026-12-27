package com.prashanna.jobportal.user.service;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import com.prashanna.jobportal.user.payload.RefreshToken;
import com.prashanna.jobportal.user.service.impl.RefreshTokenImpl;

import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

@Service
@RequiredArgsConstructor
public class RedisService {
    private final StringRedisTemplate redisTemplate;
    private final JsonMapper mapper;
    public final static Duration REFRESH_TTL = Duration.ofDays(7);
    private static final String USER_SESSIONS_PREFIX = "user-sessions:";

    public void setToRedis(String key, Object value) {

        try {
            redisTemplate.opsForValue().set(key, mapper.writeValueAsString(value), REFRESH_TTL);
        } catch (JacksonException e) {
            throw new IllegalStateException("Jackson mapper failed to map");
        }

    }

    public void addUserSession(String userId, String tokenHash) {
        String userKey = USER_SESSIONS_PREFIX + userId;
        redisTemplate.opsForSet().add(userKey, tokenHash);
        redisTemplate.expire(userKey, REFRESH_TTL);
    }

    public void revokeSession(String userId, String tokenHash) {
        redisTemplate.delete(RefreshTokenImpl.PREFIX + tokenHash);
        redisTemplate.opsForSet().remove(USER_SESSIONS_PREFIX + userId, tokenHash);
    }

    public void revokeAllSessions(String userId) {
        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        script.setLocation(new ClassPathResource("redis/revoke-all-sessions.lua"));
        script.setResultType(Long.class);
        redisTemplate.execute(script, List.of(USER_SESSIONS_PREFIX + userId), RefreshTokenImpl.PREFIX);
    }

    public Optional<RefreshToken> getFromRedis(String key) {
        String value = redisTemplate.opsForValue()
                .get(key);

        if (value == null) {
            return Optional.empty();
        }

        try {
            return Optional.of(
                    mapper.readValue(
                            value,
                            RefreshToken.class));

        } catch (JacksonException ex) {
            throw new IllegalStateException(
                    "Unable to read refresh token session", ex);
        }

    }

    public void deleteKey(String key) {

        redisTemplate.delete(key);

    }

    public Long rotateRefreshToken(
            String userId,
            String oldHash,
            String newHash,
            String newValue,
            Duration ttl) {

        DefaultRedisScript<Long> script = new DefaultRedisScript<>();

        script.setLocation(
                new ClassPathResource("redis/rotate-refresh-token.lua"));

        script.setResultType(Long.class);

        return redisTemplate.execute(
                script,
                List.of(
                        RefreshTokenImpl.PREFIX + oldHash,
                        RefreshTokenImpl.PREFIX + newHash,
                        USER_SESSIONS_PREFIX + userId),
                newValue,
                String.valueOf(ttl.toSeconds()),
                oldHash,
                newHash);
    }

    public RefreshToken convertToObject(String json) {
        try {
            return mapper.readValue(json, RefreshToken.class);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to deserialize refresh token", e);
        }
    }
}
