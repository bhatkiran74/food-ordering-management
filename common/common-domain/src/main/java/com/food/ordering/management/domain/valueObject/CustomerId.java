package com.food.ordering.management.domain.valueObject;

import java.util.UUID;

public class CustomerId extends BaseId<UUID>{
    protected CustomerId(UUID value) {
        super(value);
    }
}
