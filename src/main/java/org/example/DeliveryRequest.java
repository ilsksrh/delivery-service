package org.example;

public record DeliveryRequest(
        Long productId,
        String address
) {}
