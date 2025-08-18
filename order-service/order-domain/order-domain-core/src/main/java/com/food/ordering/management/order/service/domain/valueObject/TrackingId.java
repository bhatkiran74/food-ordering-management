package com.food.ordering.management.order.service.domain.valueObject;

import com.food.ordering.management.domain.valueObject.BaseId;

import java.util.UUID;

public class TrackingId extends BaseId<UUID> {
    protected TrackingId(UUID value) {
        super(value);
    }
}
