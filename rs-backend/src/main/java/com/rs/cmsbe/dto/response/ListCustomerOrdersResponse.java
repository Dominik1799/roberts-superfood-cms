package com.rs.cmsbe.dto.response;

import java.util.List;

public record ListCustomerOrdersResponse(
        List<CustomerOrderResponse> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last) {}
