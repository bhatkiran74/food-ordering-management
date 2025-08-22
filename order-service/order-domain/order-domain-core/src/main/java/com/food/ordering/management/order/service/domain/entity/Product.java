package com.food.ordering.management.order.service.domain.entity;

import com.food.ordering.management.domain.entity.BaseEntity;
import com.food.ordering.management.domain.valueObject.Money;
import com.food.ordering.management.domain.valueObject.ProductId;

public class Product extends BaseEntity<ProductId> {

    private String name;
    private Money price;

    public Product(ProductId productId,String name, Money price) {
        super.setId(productId);
        this.name = name;
        this.price = price;
    }

    public Product(ProductId productId) {
        super.setId(productId);
    }

    public String getName() {
        return name;
    }

    public Money getPrice() {
        return price;
    }

    public void updateWithConfiremendNameAndPrice(String name, Money price) {
        this.name = name;
        this.price = price;

    }
}

