package com.food.ordering.management.order.service.domain.entity;

import com.food.ordering.management.domain.entity.AggregateRoot;
import com.food.ordering.management.domain.valueObject.*;
import com.food.ordering.management.order.service.domain.valueObject.StreetAddress;
import com.food.ordering.management.order.service.domain.valueObject.TrackingId;

import java.util.List;

public class Order extends AggregateRoot<OrderId> {

    private final CustomerId customerId;
    private final RestorantId restorantId;
    private final StreetAddress deliverAddress;
    private final Money price;
    private final List<OrderItem> items;
    private TrackingId trackingId;
    private OrderStatus status;
    private List<String> failureMessage;

    private Order(Builder builder) {
        super.setId( builder.orderId);
        customerId = builder.customerId;
        restorantId = builder.restorantId;
        deliverAddress = builder.deliverAddress;
        price = builder.price;
        items = builder.items;
        trackingId = builder.trackingId;
        status = builder.status;
        failureMessage = builder.failureMessage;
    }


    public static final class Builder {
        private OrderId orderId;
        private CustomerId customerId;
        private RestorantId restorantId;
        private StreetAddress deliverAddress;
        private Money price;
        private List<OrderItem> items;
        private TrackingId trackingId;
        private OrderStatus status;
        private List<String> failureMessage;

        private Builder() {
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder orderId(OrderId val) {
            orderId = val;
            return this;
        }

        public Builder customerId(CustomerId val) {
            customerId = val;
            return this;
        }

        public Builder restorantId(RestorantId val) {
            restorantId = val;
            return this;
        }

        public Builder deliverAddress(StreetAddress val) {
            deliverAddress = val;
            return this;
        }

        public Builder price(Money val) {
            price = val;
            return this;
        }

        public Builder items(List<OrderItem> val) {
            items = val;
            return this;
        }

        public Builder trackingId(TrackingId val) {
            trackingId = val;
            return this;
        }

        public Builder status(OrderStatus val) {
            status = val;
            return this;
        }

        public Builder failureMessage(List<String> val) {
            failureMessage = val;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }
}
