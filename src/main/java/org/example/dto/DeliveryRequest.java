package org.example.dto;

public record DeliveryRequest(
        Long productId,
        String address
) {}
