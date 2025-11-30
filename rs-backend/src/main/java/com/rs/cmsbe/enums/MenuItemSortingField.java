package com.rs.cmsbe.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MenuItemSortingField implements SortingField {
    NAME("name"),
    PRICE_EUR_CENTS("priceEurCents"),
    DESCRIPTION("description");

    private final String entityFieldName;
}
