package com.food.ordering.management.order.service.domain.entity;

import com.food.ordering.management.domain.entity.AggregateRoot;
import com.food.ordering.management.domain.valueObject.RestorantId;

import java.util.List;

public class Restaurant extends AggregateRoot<RestorantId> {
    private final List<Product> products;
    private Boolean active;

    private Restaurant(Builder builder) {
        super.setId(builder.restorantId);
        products = builder.products;
        active = builder.active;
    }

    public List<Product> getProducts() {
        return products;
    }

    public boolean isActive() {
        return active;
    }


    public static final class Builder {
        private RestorantId restorantId;
        private List<Product> products;
        private boolean active;

        private Builder() {
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder restorantId(RestorantId val) {
            restorantId = val;
            return this;
        }

        public Builder products(List<Product> val) {
            products = val;
            return this;
        }

        public Builder active(Boolean val) {
            active = val;
            return this;
        }

        public Restaurant build() {
            return new Restaurant(this);
        }
    }
}
