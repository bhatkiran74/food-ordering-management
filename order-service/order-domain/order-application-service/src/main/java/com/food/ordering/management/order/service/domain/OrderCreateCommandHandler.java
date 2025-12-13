package com.food.ordering.management.order.service.domain;


import com.food.ordering.management.order.service.domain.dto.create.CreateOrderCommand;
import com.food.ordering.management.order.service.domain.dto.create.CreateOrderResponse;
import com.food.ordering.management.order.service.domain.entity.Customer;
import com.food.ordering.management.order.service.domain.entity.Order;
import com.food.ordering.management.order.service.domain.entity.Restaurant;
import com.food.ordering.management.order.service.domain.event.OrderCreateEvent;
import com.food.ordering.management.order.service.domain.exception.OrderDomainException;
import com.food.ordering.management.order.service.domain.mapper.OrderDataMapper;
import com.food.ordering.management.order.service.domain.port.output.message.publisher.payment.OrderCreatedPaymentRequestMessagePublisher;
import com.food.ordering.management.order.service.domain.port.output.repository.CustomerRepository;
import com.food.ordering.management.order.service.domain.port.output.repository.OrderRepository;
import com.food.ordering.management.order.service.domain.port.output.repository.RestaurantRepository;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Component
@Slf4j
public class OrderCreateCommandHandler {

    private final OrderCreateHelper orderCreateHelper;
    private final OrderDataMapper orderDataMapper;

    private final OrderCreatedPaymentRequestMessagePublisher orderCreatedPaymentRequestMessagePublisher;

    public OrderCreateCommandHandler(OrderCreateHelper orderCreateHelper, OrderDataMapper orderDataMapper, OrderCreatedPaymentRequestMessagePublisher orderCreatedPaymentRequestMessagePublisher) {
        this.orderCreateHelper = orderCreateHelper;
        this.orderDataMapper = orderDataMapper;
        this.orderCreatedPaymentRequestMessagePublisher = orderCreatedPaymentRequestMessagePublisher;
    }

    public CreateOrderResponse createOrder(CreateOrderCommand createOrderCommand) {
        OrderCreateEvent orderCreatedEvent = orderCreateHelper.persistOrder(createOrderCommand);

        log.info("Order with id: {} => created successfully", orderCreatedEvent.getOrder().getId().getValue());

        System.out.println(orderCreatedEvent+"=>>>>>");
//        orderCreatedPaymentRequestMessagePublisher.publish(orderCreatedEvent);

        return orderDataMapper.orderToCreateOrderResponse(orderCreatedEvent.getOrder(),
                "Order created successfully");
    }

}
