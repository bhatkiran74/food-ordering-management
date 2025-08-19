package com.food.ordering.management.order.service.domain;

import com.food.ordering.management.order.service.domain.entity.Order;
import com.food.ordering.management.order.service.domain.entity.Restaurant;
import com.food.ordering.management.order.service.domain.event.OrderCancelledEvent;
import com.food.ordering.management.order.service.domain.event.OrderCreateEvent;
import com.food.ordering.management.order.service.domain.event.OrderPaidEvent;

import java.util.List;

public interface OrderDomainService {

    OrderCreateEvent validateAndInitiateOrder(Order order, Restaurant restaurant);

    OrderPaidEvent payOrder(Order order);

    void approveOrder(Order order);

    OrderCancelledEvent cancleOrderPayment(Order order, List<String> failureMessage);

    void cancleOrder(Order order, List<String> failureMessage);
}
