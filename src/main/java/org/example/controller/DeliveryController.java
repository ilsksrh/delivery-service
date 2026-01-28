package org.example.controller;

import org.example.dto.DeliveryRequest;
import org.example.dto.DeliveryStatusDto;
import org.example.service.DeduplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    private final Map<Long, String> deliveries = new ConcurrentHashMap<>();
    private final DeduplicationService deduplicationService;

    public DeliveryController(DeduplicationService deduplicationService) {
        this.deduplicationService = deduplicationService;
    }

    @PostMapping
    public ResponseEntity<String> createDelivery(
            @RequestBody DeliveryRequest request
    ) {
        if (deduplicationService.isDuplicate(request)) {
            return ResponseEntity.status(409).body("DUPLICATE");
        }

        return ResponseEntity.status(201).body("CREATED");
    }

    @GetMapping("/statuses")
    public List<DeliveryStatusDto> getStatuses(
            @RequestParam("productIds") List<Long> productIds
    ) {
        return productIds.stream()
                .map(id -> new DeliveryStatusDto(
                        id,
                        deliveries.getOrDefault(id, "NOT_FOUND")
                ))
                .toList();
    }
}
