package com.rs.cmsbe.dto.response;

public record OrderItemResponse(
        Integer quantity,
        MenuItemResponse menuItem,
        Integer priceAtOrderTimeEurCents
) {
}
