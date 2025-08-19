package com.food.ordering.management.domain.event.publisher;

import com.food.ordering.management.domain.event.DomainEvent;

public interface DomainEventPublisher <T extends DomainEvent>{

    void publish(T DomainEvent);
}
