package org.example.dto;

import java.math.BigDecimal;

public record DeliveryRequest(
        String nameDto,
        BigDecimal priceDto,
        String address
) {}