package com.food.ordering.management.order.service.domain;

import com.food.ordering.management.order.service.domain.dto.track.TrackOrderQuery;
import com.food.ordering.management.order.service.domain.dto.track.TrackOrderResponse;
import com.food.ordering.management.order.service.domain.entity.Order;
import com.food.ordering.management.order.service.domain.exception.OrderNotFoundException;
import com.food.ordering.management.order.service.domain.mapper.OrderDataMapper;
import com.food.ordering.management.order.service.domain.port.output.repository.OrderRepository;
import com.food.ordering.management.order.service.domain.valueObject.TrackingId;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
public class OrderTrackCommandHandler {

    private final OrderDataMapper orderDataMapper;

    private final OrderRepository orderRepository;

    public OrderTrackCommandHandler(OrderDataMapper orderDataMapper, OrderRepository orderRepository) {
        this.orderDataMapper = orderDataMapper;
        this.orderRepository = orderRepository;
    }


    public TrackOrderResponse trackOrder(TrackOrderQuery trackOrderQuery) {

        Optional<Order> orderRes = orderRepository.findBytrackingId(new TrackingId(trackOrderQuery.getOrderTrackingId()));

        if (orderRes.isEmpty()) {
            log.warn("Could not find order with tracking id: {}", trackOrderQuery.getOrderTrackingId());
            throw new OrderNotFoundException("Could not find order with tracking id: " +
                    trackOrderQuery.getOrderTrackingId());

        }
        return orderDataMapper.orderToTrackOrderResponse(orderRes.get());
    }
}
