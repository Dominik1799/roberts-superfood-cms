package com.rs.cmsbe.dto.request;

import java.util.UUID;

public record OrderItemCreateRequest(
        UUID menuItemId,
        Integer quantity
) {
}
