package com.rs.cmsbe.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CustomerOrderSortingField implements SortingField {
    CREATED_AT("createdAt"),
    CUSTOMER_NAME("customerName"),
    FINISHED("finished"),
    CUSTOMER_EMAIL("customerEmail"),
    CUSTOMER_PHONE_NUMBER("customerPhoneNumber"),
    DELIVERY_ADDRESS("deliveryAddress"),
    TOTAL_PRICE_EUR_CENTS("totalPriceEurCents");

    private final String entityFieldName;
}
