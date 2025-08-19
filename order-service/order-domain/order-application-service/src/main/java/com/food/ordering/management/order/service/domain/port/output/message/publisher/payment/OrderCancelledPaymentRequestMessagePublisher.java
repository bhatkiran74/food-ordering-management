package com.food.ordering.management.order.service.domain.port.output.message.publisher.payment;

import com.food.ordering.management.domain.event.publisher.DomainEventPublisher;
import com.food.ordering.management.order.service.domain.event.OrderCancelledEvent;

public interface OrderCancelledPaymentRequestMessagePublisher
extends DomainEventPublisher<OrderCancelledEvent>
{
}
