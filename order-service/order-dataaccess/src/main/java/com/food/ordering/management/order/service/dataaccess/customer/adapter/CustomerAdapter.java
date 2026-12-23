package com.food.ordering.management.order.service.dataaccess.customer.adapter;

import com.food.ordering.management.order.service.dataaccess.customer.mapper.CustomerDataAccessMapper;
import com.food.ordering.management.order.service.dataaccess.customer.repository.CustomerJpaRepository;
import com.food.ordering.management.order.service.domain.entity.Customer;
import com.food.ordering.management.order.service.domain.port.output.repository.CustomerRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class CustomerAdapter implements CustomerRepository {


    private final CustomerJpaRepository customerJpaRepository;
    private final CustomerDataAccessMapper customerDataAccessMapper;

    public CustomerAdapter(CustomerJpaRepository customerJpaRepository, CustomerDataAccessMapper customerDataAccessMapper) {
        this.customerJpaRepository = customerJpaRepository;
        this.customerDataAccessMapper = customerDataAccessMapper;
    }


    @Override
    public Optional<Customer> findCustomer(UUID customerId) {
        return customerJpaRepository.findById(customerId)
                .map(customerDataAccessMapper::customerEntityToCustomer);
    }
}
