package com.food.ordering.management.order.service.domain.port.input.message.listener.restaurantapproval;

import com.food.ordering.management.order.service.domain.dto.message.RestaurantApprovalResponse;

public interface RestaurantApprovalResponseMessageListener {
    void orderApproved(RestaurantApprovalResponse restaurantApprovalResponse);
    void orderrejected(RestaurantApprovalResponse restaurantApprovalResponse);
}
