package com.prashanna.jobportal.user.payload;

import java.time.Instant;

public record RefreshToken(
        String userId,
        String sessionId,
        Instant createdAt) {
}
