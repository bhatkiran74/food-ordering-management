package com.food.ordering.management.order.service.messaging.mapper;

import com.food.ordering.management.domain.valueObject.OrderApprovalStatus;
import com.food.ordering.management.domain.valueObject.PaymentStatus;
import com.food.ordering.management.kafka.order.avro.model.*;
import com.food.ordering.management.order.service.domain.dto.message.PaymentResponse;
import com.food.ordering.management.order.service.domain.dto.message.RestaurantApprovalResponse;
import com.food.ordering.management.order.service.domain.entity.Order;
import com.food.ordering.management.order.service.domain.event.OrderCancelledEvent;
import com.food.ordering.management.order.service.domain.event.OrderCreateEvent;
import com.food.ordering.management.order.service.domain.event.OrderPaidEvent;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.stream.Collectors;


@Component
public class OrderMessagingDataMapper {


    public PaymentRequestAvroModel orderCreatedEventToPaymentRequestAvroModel(OrderCreateEvent orderCreateEvent) {
        Order order = orderCreateEvent.getOrder();

        return PaymentRequestAvroModel.newBuilder()
                .setId(UUID.randomUUID())
                .setSagaId(null)
                .setCustomerId(order.getCustomerId().getValue())
                .setOrderId(order.getId().getValue())
                .setPrice(order.getPrice().getAmount())
                .setCreatedAt(orderCreateEvent.getCreatedAt().toInstant())
                .setPaymentOrderStatus(PaymentOrderStatus.PENDING)
                .build();


    }

    public PaymentRequestAvroModel orderCancelledEventToPaymentRequestAvroModel(OrderCancelledEvent orderCancelledEvent) {
        Order order = orderCancelledEvent.getOrder();

        return PaymentRequestAvroModel.newBuilder()
                .setId(UUID.randomUUID())
                .setSagaId(null)
                .setCustomerId(order.getCustomerId().getValue())
                .setOrderId(order.getId().getValue())
                .setPrice(order.getPrice().getAmount())
                .setCreatedAt(orderCancelledEvent.getCreatedAt().toInstant())
                .setPaymentOrderStatus(PaymentOrderStatus.CANCELLED)
                .build();


    }

    public RestaurantApprovalRequestAvroModel orderPaidEventToRestaurantApprovalRequestAvroModel(OrderPaidEvent orderPaidEvent){
        Order order = orderPaidEvent.getOrder();

        return RestaurantApprovalRequestAvroModel.newBuilder()
                .setId(UUID.randomUUID())
                .setSagaId(null)
                .setOrderId(order.getId().getValue())
                .setRestaurantId(order.getRestaurantId().getValue())
                .setOrderId(order.getId().getValue())
                .setRestaurantOrderStatus(RestaurantOrderStatus.valueOf(order.getStatus().name()))
                .setProducts(order.getItems().stream()
                        .map(orderItem ->
                                Product.newBuilder()
                                        .setId(orderItem.getProduct().getId().getValue().toString())
                                        .setQuantity(orderItem.getQuantity())
                                        .build()
                        ).collect(Collectors.toList()))
                .setPrice(order.getPrice().getAmount())
                .setCreatedAt(orderPaidEvent.getCreatedAt().toInstant())
                .setRestaurantOrderStatus(RestaurantOrderStatus.PAID)
                .build();


    }


    public PaymentResponse paymentResponseAvroModelToPaymentResponse(PaymentResponseAvroModel paymentResponseAvroModel) {

    return PaymentResponse.builder()
            .id(paymentResponseAvroModel.getId().toString())
            .sagaId(null)
            .paymentId(paymentResponseAvroModel.getPaymentId().toString())
            .customerId(paymentResponseAvroModel.getCustomerId().toString())
            .orderId(paymentResponseAvroModel.getOrderId().toString())
            .price(paymentResponseAvroModel.getPrice())
            .createdAt(paymentResponseAvroModel.getCreatedAt())
            .status(PaymentStatus.valueOf(paymentResponseAvroModel.getPaymentStatus().name()))
            .failureMessage(paymentResponseAvroModel.getFailureMessages())
            .build();
    }

    public RestaurantApprovalResponse approvalResponseAvroModelToApprovalResponse(RestaurantApprovalResponseAvroModel restaurantApprovalResponseAvroModel ) {

        return RestaurantApprovalResponse.builder()
                .id(restaurantApprovalResponseAvroModel.getId().toString())
                .sagaId(null)
                .orderId(restaurantApprovalResponseAvroModel.getOrderId().toString())
                .restaurantId(restaurantApprovalResponseAvroModel.getRestaurantId().toString())
                .createdAt(restaurantApprovalResponseAvroModel.getCreatedAt())
                .orderApprovalStatus(OrderApprovalStatus.valueOf(restaurantApprovalResponseAvroModel.getOrderApprovalStatus().name()))
                .failureMessage(restaurantApprovalResponseAvroModel.getFailureMessages())
                .build();
    }
}
