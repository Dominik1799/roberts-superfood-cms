package com.rs.cmsbe.dto.response;

import java.util.UUID;

public record MenuItemResponse(
        UUID id,
        String name,
        String description,
        Integer priceEurCents,
        boolean active
) {
}
