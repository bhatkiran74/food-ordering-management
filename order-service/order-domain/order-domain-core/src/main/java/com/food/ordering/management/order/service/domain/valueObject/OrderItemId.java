package com.food.ordering.management.order.service.domain.valueObject;

import com.food.ordering.management.domain.valueObject.BaseId;

public class OrderItemId extends BaseId<Long> {
    protected OrderItemId(Long value) {
        super(value);
    }
}
