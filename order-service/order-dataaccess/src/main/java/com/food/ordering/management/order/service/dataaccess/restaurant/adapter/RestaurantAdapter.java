package com.food.ordering.management.order.service.dataaccess.restaurant.adapter;

import com.food.ordering.management.order.service.dataaccess.restaurant.entity.RestaurantEntity;
import com.food.ordering.management.order.service.dataaccess.restaurant.mapper.ResturantDataAccessMapper;
import com.food.ordering.management.order.service.dataaccess.restaurant.repository.RestaurantJpaRepository;
import com.food.ordering.management.order.service.domain.entity.Restaurant;
import com.food.ordering.management.order.service.domain.port.output.repository.RestaurantRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class RestaurantAdapter implements RestaurantRepository {

    private final RestaurantJpaRepository restaurantJpaRepository;
    private final ResturantDataAccessMapper resturantDataAccessMapper;

    public RestaurantAdapter(RestaurantJpaRepository restaurantJpaRepository, ResturantDataAccessMapper resturantDataAccessMapper) {
        this.restaurantJpaRepository = restaurantJpaRepository;
        this.resturantDataAccessMapper = resturantDataAccessMapper;
    }


    @Override
    public Optional<Restaurant> findRestaurantInformation(Restaurant restaurant) {
        List<UUID> restaurantProducts = resturantDataAccessMapper.restaurantToRestaurantProducts(restaurant);

        Optional<List<RestaurantEntity>> restaurantEntities =
                restaurantJpaRepository.findByRestaurantIdAndProductIdIn(restaurant.getId().getValue(), restaurantProducts);

        return restaurantEntities.map(resturantDataAccessMapper::restaurantEntityToRestaurant);
    }
}
