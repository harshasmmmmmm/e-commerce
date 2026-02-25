package com.example.demo.repo;

import com.example.demo.entity.Customer;
import com.example.demo.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepo extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByCustomer(Customer customer);
}