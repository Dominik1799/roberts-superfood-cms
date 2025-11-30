package com.rs.cmsbe.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum OrderItemSortingField implements SortingField {
    QUANTITY("quantity"),
    PRICE_AT_ORDER_TIME_EUR_CENTS("priceAtOrderTimeEurCents"),
    MENU_ITEM_NAME("menuItem.name");


    private final String entityFieldName;
}
