package com.furniture.furniturebackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.furniture.furniturebackend.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
