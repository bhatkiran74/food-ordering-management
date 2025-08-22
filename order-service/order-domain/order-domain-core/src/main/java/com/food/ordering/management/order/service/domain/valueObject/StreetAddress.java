package com.food.ordering.management.order.service.domain.valueObject;


import java.util.Objects;
import java.util.UUID;

public class StreetAddress {
    private final UUID id;
    private final String Street1;
    private final String Street2;
    private final String Street3;
    private final String city;
    private final String state;
    private final String postelCode;

    public StreetAddress(UUID id, String street1, String street2, String street3, String city, String state, String postelCode) {
        this.id = id;
        Street1 = street1;
        Street2 = street2;
        Street3 = street3;
        this.city = city;
        this.state = state;
        this.postelCode = postelCode;
    }

    public StreetAddress(UUID id, String street1, String city, String postelCode) {
        this.id = id;
        Street1 = street1;
        this.city = city;
        this.postelCode = postelCode;
    }




    public UUID getId() {
        return id;
    }

    public String getStreet1() {
        return Street1;
    }

    public String getStreet2() {
        return Street2;
    }

    public String getStreet3() {
        return Street3;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPostelCode() {
        return postelCode;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StreetAddress that = (StreetAddress) o;
        return Objects.equals(id, that.id) && Objects.equals(Street1, that.Street1) && Objects.equals(Street2, that.Street2) && Objects.equals(Street3, that.Street3) && Objects.equals(city, that.city) && Objects.equals(state, that.state) && Objects.equals(postelCode, that.postelCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, Street1, Street2, Street3, city, state, postelCode);
    }
}
