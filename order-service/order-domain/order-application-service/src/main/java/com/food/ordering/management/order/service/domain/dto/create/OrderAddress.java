package com.food.ordering.management.order.service.domain.dto.create;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class OrderAddress {

    @NotNull
    @Max(value = 50)
    private final String street1;


    @NotNull
    @Max(value = 50)
    private final String street2;


    @NotNull
    @Max(value = 50)
    private final String street3;

    @NotNull
    @Max(value = 10)
    private final String postalCode;

    @NotNull
    @Max(value = 50)
    private final String city;

    @NotNull
    @Max(value = 50)
    private final String state;
}
