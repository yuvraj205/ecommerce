package com.ecom.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.app.models.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}
