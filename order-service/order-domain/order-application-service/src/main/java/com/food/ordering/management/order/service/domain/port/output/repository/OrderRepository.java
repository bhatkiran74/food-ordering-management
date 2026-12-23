package com.food.ordering.management.order.service.domain.port.output.repository;

import com.food.ordering.management.order.service.domain.entity.Order;
import com.food.ordering.management.order.service.domain.valueObject.TrackingId;

import java.util.Optional;

public interface OrderRepository {


    Order save(Order order);

    Optional<Order> findBytrackingId(TrackingId trackingId);
}
