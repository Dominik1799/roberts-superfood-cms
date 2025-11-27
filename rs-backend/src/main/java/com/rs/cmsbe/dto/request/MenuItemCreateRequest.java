package com.rs.cmsbe.dto.request;

public record MenuItemCreateRequest(
        String name,
        String description,
        Integer priceEurCents
) {
}
