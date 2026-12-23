package com.food.ordering.management.order.service.domain.port.input.message.listener.payment;

import com.food.ordering.management.order.service.domain.dto.message.PaymentResponse;

public interface PaymentResponseMessageListener {

    void paymentCompleted(PaymentResponse paymentResponse);
    void paymentCancelled(PaymentResponse paymentResponse);
}
