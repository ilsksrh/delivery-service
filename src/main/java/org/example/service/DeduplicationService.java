package org.example.service;

import org.example.dto.DeliveryRequest;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


@Service
public class DeduplicationService {

    private static final Duration WINDOW = Duration.ofSeconds(2);

    private final Map<String, Instant> lastRequests = new ConcurrentHashMap<>();

    public boolean isDuplicate(DeliveryRequest request) {
        String key = request.nameDto()
                + ":" + request.priceDto()
                + ":" + request.address();

        Instant now = Instant.now();
        final boolean[] duplicate = {false};

        lastRequests.compute(key, (k, lastTime) -> {
            if (lastTime != null) {
                long diff = Duration.between(lastTime, now).toMillis();
                if (diff < WINDOW.toMillis()) {
                    System.out.println(
                            "[DEDUP] DUPLICATE | key=" + k + " | diff=" + diff + " ms"
                    );
                    duplicate[0] = true;
                    return lastTime;
                }
            }

            System.out.println("[DEDUP] ACCEPTED | key=" + k);
            return now;
        });

        return duplicate[0];
    }
}