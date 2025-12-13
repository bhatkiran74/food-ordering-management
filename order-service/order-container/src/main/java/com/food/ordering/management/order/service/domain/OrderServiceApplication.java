package com.food.ordering.management.order.service.domain;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "com.food.ordering.management.order.service.dataaccess")
@EntityScan(basePackages = "com.food.ordering.management.order.service.dataaccess")
@SpringBootApplication(scanBasePackages = "com.food.ordering.management")
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
}
