package com.rs.cmsbe.dto.response;

import java.util.List;

public record ListMenuItemsResponse(
    List<MenuItemResponse> content,
    int page,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last
) {
}
