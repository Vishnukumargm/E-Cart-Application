package com.springboot.E_Cart.Repository;

import java.util.Optional;

import com.springboot.E_Cart.Entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;



public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByReferenceId(String referenceId);
}