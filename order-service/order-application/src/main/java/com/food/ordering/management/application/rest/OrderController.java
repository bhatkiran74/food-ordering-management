package com.food.ordering.management.application.rest;


import com.food.ordering.management.order.service.domain.dto.create.CreateOrderCommand;
import com.food.ordering.management.order.service.domain.dto.create.CreateOrderResponse;
import com.food.ordering.management.order.service.domain.dto.track.TrackOrderQuery;
import com.food.ordering.management.order.service.domain.dto.track.TrackOrderResponse;
import com.food.ordering.management.order.service.domain.port.input.service.OrderApplicationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping(value = "/orders", produces = "application/vnd.api.v1+json")
public class OrderController {

    private OrderApplicationService orderApplicationService;

    public OrderController(OrderApplicationService orderApplicationService) {
        this.orderApplicationService = orderApplicationService;
    }


    @PostMapping("/createOrder")
    ResponseEntity<CreateOrderResponse> createOrder(@RequestBody CreateOrderCommand createOrderCommand) {
        log.info("Creating order for customer: {}", createOrderCommand.getCustomerId());
        CreateOrderResponse createOrderResponse = orderApplicationService.createOrder(createOrderCommand);
        log.info("Created order with id: {}", createOrderResponse.getOrderTrackingId());
        return new ResponseEntity<>(createOrderResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{trackingId}")
    ResponseEntity<TrackOrderResponse> getOrderByTrackingId(@PathVariable UUID trackingId) {
        log.info("Getting order by tracking id: {}", trackingId);
        TrackOrderResponse response = orderApplicationService.trackOrder(TrackOrderQuery.builder()
                .orderTrackingId(trackingId)
                .build());
        log.info("Got order with id: {}", response.getOrderTrackingId());
        return new ResponseEntity<>(response, HttpStatus.OK);

    }

}
