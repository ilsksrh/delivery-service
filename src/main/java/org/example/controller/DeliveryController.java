package org.example.controller;

import org.example.dto.DeliveryRequest;
import org.example.dto.DeliveryStatusDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {
    private final Map<Long, String> deliveries = new ConcurrentHashMap<>();

    @PostMapping
    public ResponseEntity<Void> createDelivery(@RequestBody DeliveryRequest request) {
        deliveries.put(request.productId(), "PENDING");
        System.out.println("Delivery created for product "
                + request.productId()
                + " to address "
                + request.address());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/statuses")
    public List<DeliveryStatusDto> getStatuses(@RequestParam("productIds") List<Long> productIds) {
        return productIds.stream()
                .map(id -> new DeliveryStatusDto(id, deliveries.getOrDefault(id, "NOT_FOUND")))
                .toList();
    }
}
