package com.rs.cmsbe.dto.request;

import java.util.List;

public record CustomerOrderCreateRequest(
        List<OrderItemCreateRequest> orderItems,
        String specialInstructions,
        String customerName,
        String customerEmail,
        String customerPhoneNumber,
        String deliveryAddress
) {}
