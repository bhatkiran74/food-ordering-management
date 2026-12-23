package com.food.ordering.management.order.service.domain.port.output.message.publisher.restaurantapproval;

import com.food.ordering.management.domain.event.publisher.DomainEventPublisher;
import com.food.ordering.management.order.service.domain.event.OrderPaidEvent;

public interface OrderPaidRestaurantRequestMessagePublisher extends DomainEventPublisher<OrderPaidEvent> {
}
