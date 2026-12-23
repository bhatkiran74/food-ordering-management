package com.food.ordering.management.order.service.dataaccess.customer.mapper;

import com.food.ordering.management.domain.valueObject.CustomerId;
import com.food.ordering.management.order.service.dataaccess.customer.entity.CustomerEntity;
import com.food.ordering.management.order.service.domain.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerDataAccessMapper {


    public Customer customerEntityToCustomer(CustomerEntity customerEntity) {
        return new Customer(new CustomerId(customerEntity.getId()));
    }
}
