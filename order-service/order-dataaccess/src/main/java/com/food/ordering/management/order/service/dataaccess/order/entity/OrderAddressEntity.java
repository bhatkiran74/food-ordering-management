package com.food.ordering.management.order.service.dataaccess.order.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "order_address")
public class OrderAddressEntity {

    @Id
    private UUID id;

    private String Street1;
    private String Street2;
    private String Street3;
    private String city;
    private String state;
    private String postelCode;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id")
    private OrderEntity order;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderAddressEntity that = (OrderAddressEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(Street1, that.Street1) && Objects.equals(Street2, that.Street2) && Objects.equals(Street3, that.Street3) && Objects.equals(city, that.city) && Objects.equals(state, that.state) && Objects.equals(postelCode, that.postelCode) && Objects.equals(order, that.order);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
