package com.food.ordering.management.order.service.domain.mapper;


import com.food.ordering.management.domain.valueObject.CustomerId;
import com.food.ordering.management.domain.valueObject.Money;
import com.food.ordering.management.domain.valueObject.ProductId;
import com.food.ordering.management.domain.valueObject.RestorantId;
import com.food.ordering.management.order.service.domain.dto.create.CreateOrderCommand;
import com.food.ordering.management.order.service.domain.dto.create.CreateOrderResponse;
import com.food.ordering.management.order.service.domain.dto.create.OrderAddress;
import com.food.ordering.management.order.service.domain.dto.track.TrackOrderResponse;
import com.food.ordering.management.order.service.domain.entity.Order;
import com.food.ordering.management.order.service.domain.entity.OrderItem;
import com.food.ordering.management.order.service.domain.entity.Product;
import com.food.ordering.management.order.service.domain.entity.Restaurant;
import com.food.ordering.management.order.service.domain.valueObject.OrderItemId;
import com.food.ordering.management.order.service.domain.valueObject.StreetAddress;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class OrderDataMapper {


    public TrackOrderResponse orderToTrackOrderResponse(Order order){

        return TrackOrderResponse.builder()
                .orderTrackingId(order.getTrackingId().getValue())
                .status(order.getStatus())
                .failureMessage(order.getFailureMessage())
                .build();
    }

    public Restaurant createOrderCommandToRestaurant(CreateOrderCommand createOrderCommand){
        return Restaurant.Builder.builder()
                .restorantId(new RestorantId(createOrderCommand.getRestaurantId()))
                .products(createOrderCommand.getItems().stream().map(orderItem ->
                        new Product(new ProductId(orderItem.getProductId())))
                                .collect(Collectors.toList())
                        )
                .build();
    }

    public Order createOrderCommandToOrder(CreateOrderCommand createOrderCommand){
        return Order.Builder.builder()
                .customerId(new CustomerId(createOrderCommand.getCustomerId()))
                .restorantId(new RestorantId(createOrderCommand.getRestaurantId()))
                .deliverAddress(orderAddressToStreetAddress(createOrderCommand.getAddress()))
                .price(new Money(createOrderCommand.getPrice()))
                .items(orderItemsToOrderItemsEntities(createOrderCommand.getItems()))
                .build();
    }

    private List<OrderItem> orderItemsToOrderItemsEntities(@NotNull List<com.food.ordering.management.order.service.domain.dto.create.OrderItem> items) {

        return items.stream().map(item -> OrderItem.Builder.builder()
                        .product(new Product(new ProductId(item.getProductId())))
                        .price(new Money(item.getPrice()))
                        .quantity(item.getQuantity())
                        .subTotal(new Money(item.getSubTotal()))
                        .build())
                .collect(Collectors.toList());

    }
    private StreetAddress orderAddressToStreetAddress(@NotNull OrderAddress address) {
        return new StreetAddress(
                UUID.randomUUID(),
                address.getStreet1(),
                address.getStreet2(),
                address.getStreet3(),
                address.getPostalCode(),
                address.getState(),
                address.getCity()
        );
    }

    public CreateOrderResponse orderToCreateOrderResponse(Order order, String message){
        return CreateOrderResponse.builder()
                .orderTrackingId(order.getTrackingId().getValue())
                .status(order.getStatus())
                .message(message)
                .build();
    }
}
