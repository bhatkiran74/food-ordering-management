package com.food.ordering.management.domain.valueObject;

import java.util.UUID;

public class RestorantId extends BaseId<UUID>{
    protected RestorantId(UUID value) {
        super(value);
    }
}
