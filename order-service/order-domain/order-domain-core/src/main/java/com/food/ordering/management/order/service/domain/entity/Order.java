package com.food.ordering.management.order.service.domain.entity;

import com.food.ordering.management.domain.entity.AggregateRoot;
import com.food.ordering.management.domain.valueObject.*;
import com.food.ordering.management.order.service.domain.exception.OrderDomainException;
import com.food.ordering.management.order.service.domain.valueObject.OrderItemId;
import com.food.ordering.management.order.service.domain.valueObject.StreetAddress;
import com.food.ordering.management.order.service.domain.valueObject.TrackingId;
import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Getter
public class Order extends AggregateRoot<OrderId> {

    private final CustomerId customerId;
    private final RestaurantId restaurantId;
    private final StreetAddress deliverAddress;
    private final Money price;
    private final List<OrderItem> items;
    private TrackingId trackingId;
    private OrderStatus status;
    private List<String> failureMessage;

    public static final String FAILURE_MESSAGE_DELIMITER = ",";

    private Order(Builder builder) {
        super.setId(builder.orderId);
        customerId = builder.customerId;
        restaurantId = builder.restaurantId;
        deliverAddress = builder.deliverAddress;
        price = builder.price;
        items = builder.items;
        trackingId = builder.trackingId;
        status = builder.status;
        failureMessage = builder.failureMessage;
    }

    public void initializeOrder() {

        setId(new OrderId(UUID.randomUUID()));
        trackingId = new TrackingId(UUID.randomUUID());

        this.status = OrderStatus.PENDING;
        initializeOrderItems();


    }

    public void validateOrder() {
        validateInitialOrder();
        validateTotalPrice();
        validateItemsPrice();
    }


    public void pay() {
        if (status != OrderStatus.PENDING) {
            throw new OrderDomainException("Order is not correct state for pay operation");
        }
        status = OrderStatus.PAID;
    }

    public void approve() {
        if (status != OrderStatus.PAID) {
            throw new OrderDomainException("Order is not correct state for approve operation");
        }
        status = OrderStatus.APPROVED;
    }

    public void initCancle(List<String> failureMessage) {
        if (status != OrderStatus.PAID) {
            throw new OrderDomainException("Order is not correct state for initCancle operation");
        }
        status = OrderStatus.CANCELLING;

        updateFailureMessage(failureMessage);
    }

    public void cancle(List<String> failureMessage) {

        if (!(status == OrderStatus.CANCELLING || status == OrderStatus.PENDING)) {
            throw new OrderDomainException("Order is not correct state for cancle operation");
        }

        status = OrderStatus.CANCELED;
        updateFailureMessage(failureMessage);
    }

    private void updateFailureMessage(List<String> failureMessage) {
        if (this.failureMessage != null && failureMessage != null) {
            this.failureMessage.addAll(failureMessage.stream().filter(message -> !message.isEmpty()).toList());
        }

        if (this.failureMessage == null) {
            this.failureMessage = failureMessage;
        }
    }


    private void validateItemsPrice() {
        Money orderItemsTotal = items.stream().map(item -> {
            validateItemPrice(item);

            return item.getSubTotal();
        }).reduce(Money.ZERO, Money::add);

        if (!price.equals(orderItemsTotal)) {
            throw new OrderDomainException("Order Total price not matching");
        }
    }

    private void validateItemPrice(OrderItem item) {
        if (!item.isPriceValid()) {
            throw new OrderDomainException("Order Item price: " + price.getAmount() + " is not equal to order items total" +
                    item.getProduct().getId().getValue()
            );
        }
    }

    private void validateTotalPrice() {
        if (price == null || !price.isGreaterThanZero()) {
            throw new OrderDomainException("Total price must be greater than ZERO");
        }
    }

    void validateInitialOrder() {
        if (status != null || getId() != null) {
            throw new OrderDomainException("Order is not in correct state for initialization");
        }
    }

    private void initializeOrderItems() {
        long itemId = 1;
        for (OrderItem item : items) {
            item.initializeOrderItem(super.getId(), new OrderItemId(itemId++));
        }
    }


    public static final class Builder {
        private OrderId orderId;
        private CustomerId customerId;
        private RestaurantId restaurantId;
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

        public Builder restorantId(RestaurantId val) {
            restaurantId = val;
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
