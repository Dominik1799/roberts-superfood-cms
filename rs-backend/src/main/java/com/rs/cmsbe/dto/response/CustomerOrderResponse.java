package com.rs.cmsbe.dto.response;

import java.time.OffsetDateTime;
import java.util.List;

public record CustomerOrderResponse(
        Long id,
        String customerName,
        OffsetDateTime createdAt,
        Boolean finished,
        String customerEmail,
        String customerPhoneNumber,
        String deliveryAddress,
        Integer totalPriceEurCents,
        String specialInstructions,
        List<OrderItemResponse> orderItems
) {
}
