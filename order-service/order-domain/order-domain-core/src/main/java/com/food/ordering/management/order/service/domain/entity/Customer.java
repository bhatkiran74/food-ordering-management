package com.food.ordering.management.order.service.domain.entity;

import com.food.ordering.management.domain.entity.AggregateRoot;
import com.food.ordering.management.domain.valueObject.CustomerId;

public class Customer extends AggregateRoot<CustomerId> {

    public Customer() {

    }

    public Customer(CustomerId customerId) {
        super.setId(customerId);
    }
}
