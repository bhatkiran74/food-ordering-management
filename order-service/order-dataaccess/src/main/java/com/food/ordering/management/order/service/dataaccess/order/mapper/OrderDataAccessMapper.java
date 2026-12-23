package com.food.ordering.management.order.service.dataaccess.order.mapper;


import com.food.ordering.management.domain.valueObject.*;
import com.food.ordering.management.order.service.dataaccess.order.entity.OrderAddressEntity;
import com.food.ordering.management.order.service.dataaccess.order.entity.OrderEntity;
import com.food.ordering.management.order.service.dataaccess.order.entity.OrderItemEntity;
import com.food.ordering.management.order.service.domain.entity.Order;
import com.food.ordering.management.order.service.domain.entity.OrderItem;
import com.food.ordering.management.order.service.domain.entity.Product;
import com.food.ordering.management.order.service.domain.valueObject.OrderItemId;
import com.food.ordering.management.order.service.domain.valueObject.StreetAddress;
import com.food.ordering.management.order.service.domain.valueObject.TrackingId;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static com.food.ordering.management.order.service.domain.entity.Order.FAILURE_MESSAGE_DELIMITER;

@Component
public class OrderDataAccessMapper {

    public OrderEntity orderToOrderEntity(Order order) {

        OrderEntity orderEntity = OrderEntity.builder()
                .id(order.getId().getValue())
                .customerId(order.getCustomerId().getValue())
                .restaurantId(order.getRestaurantId().getValue())
                .trackingId(order.getTrackingId().getValue())
                .price(order.getPrice().getAmount())
                .address(deliverAddressToOrderAddressEntity(order.getDeliverAddress()))
                .items(orderItemsToOrderItemEntities(order.getItems()))
                .orderStatus(order.getStatus())
                .failureMessages(order.getFailureMessage() != null ?
                        String.join(FAILURE_MESSAGE_DELIMITER, order.getFailureMessage()) : "")
                .build();

        orderEntity.getAddress().setOrder(orderEntity);
        orderEntity.getItems().forEach(orderItemEntity -> orderItemEntity.setOrder(orderEntity));
        return orderEntity;
    }


    public Order orderEntityToOrder(OrderEntity orderEntity) {
        return Order.Builder.builder()
                .orderId(new OrderId(orderEntity.getId()))
                .customerId(new CustomerId(orderEntity.getCustomerId()))
                .restorantId(new RestaurantId(orderEntity.getRestaurantId()))
                .deliverAddress(addressEntityToDeliveryAddress(orderEntity.getAddress()))
                .price(new Money(orderEntity.getPrice()))
                .items(orderItemsEntitiesToOrderItems(orderEntity.getItems()))
                .trackingId(new TrackingId(orderEntity.getTrackingId()))
                .status(orderEntity.getOrderStatus())
                .failureMessage(orderEntity.getFailureMessages().isEmpty() ? new ArrayList<>() :
                        new ArrayList<>(Arrays.asList(orderEntity.getFailureMessages().split(FAILURE_MESSAGE_DELIMITER))))
                .build();
    }

    private List<OrderItem> orderItemsEntitiesToOrderItems(List<OrderItemEntity> items) {
        return items.stream().map(orderItemEntity -> OrderItem.Builder.builder()
                .orderItemId(new OrderItemId(orderItemEntity.getId()))
                .product(new Product(new ProductId(orderItemEntity.getProductId())))
                .price(new Money(orderItemEntity.getPrice()))
                .quantity(orderItemEntity.getQuantity())
                .subTotal(new Money(orderItemEntity.getSubTotal()))
                .build()).collect(Collectors.toList());
    }


    private StreetAddress addressEntityToDeliveryAddress(OrderAddressEntity orderAddressEntity) {
        return new StreetAddress(orderAddressEntity.getId(),
                orderAddressEntity.getStreet1(),
                orderAddressEntity.getStreet2(),
                orderAddressEntity.getStreet3(),
                orderAddressEntity.getCity(),
                orderAddressEntity.getState(),
                orderAddressEntity.getPostelCode());
    }


    private List<OrderItemEntity> orderItemsToOrderItemEntities(List<OrderItem> items) {
        return items.stream().map(orderItem -> OrderItemEntity.builder()
                .id(orderItem.getId().getValue())
                .productId(orderItem.getProduct().getId().getValue())
                .price(orderItem.getPrice().getAmount())
                .quantity(orderItem.getQuantity())
                .subTotal(orderItem.getSubTotal().getAmount())
                .build()).collect(Collectors.toList());
    }

    private OrderAddressEntity deliverAddressToOrderAddressEntity(StreetAddress deliverAddress) {

        return OrderAddressEntity.builder()
                .id(deliverAddress.getId())
                .Street1(deliverAddress.getStreet1())
                .Street2(deliverAddress.getStreet2())
                .Street3(deliverAddress.getStreet3())
                .postelCode(deliverAddress.getPostelCode())
                .city(deliverAddress.getCity())
                .state(deliverAddress.getState())
                .build();

    }
}
