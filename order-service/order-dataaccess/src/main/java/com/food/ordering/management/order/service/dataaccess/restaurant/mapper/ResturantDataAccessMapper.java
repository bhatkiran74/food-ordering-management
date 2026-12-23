package com.food.ordering.management.order.service.dataaccess.restaurant.mapper;

import com.food.ordering.management.domain.valueObject.Money;
import com.food.ordering.management.domain.valueObject.ProductId;
import com.food.ordering.management.domain.valueObject.RestaurantId;
import com.food.ordering.management.order.service.dataaccess.restaurant.entity.RestaurantEntity;
import com.food.ordering.management.order.service.dataaccess.restaurant.exception.RestaurantDataAccessException;
import com.food.ordering.management.order.service.domain.entity.Product;
import com.food.ordering.management.order.service.domain.entity.Restaurant;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Component
public class ResturantDataAccessMapper {


    public List<UUID> restaurantToRestaurantProducts(Restaurant restaurant) {
        return restaurant.getProducts().stream()
                .map(product -> product.getId().getValue())
                .collect(Collectors.toList());
    }


    public Restaurant restaurantEntityToRestaurant(List<RestaurantEntity> restaurantEntities) {

        RestaurantEntity restaurantEntity = restaurantEntities.stream().findFirst().orElseThrow(() -> new RestaurantDataAccessException("Restaurant not found"));


        List<Product> restaurantProducts = restaurantEntities.stream().map(entity ->
                        new Product(new ProductId(entity.getProductId()),
                                entity.getProductName(),
                                new Money(entity.getProductPrice())))
                .collect(Collectors.toList());


        return Restaurant.Builder.builder()
                .restorantId(new RestaurantId(restaurantEntity.getRestaurantId()))
                .products(restaurantProducts)
                .active(restaurantEntity.getRestaurantActive())
                .build();
    }
}
