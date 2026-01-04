package com.furniture.furniturebackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.furniture.furniturebackend.model.Furniture;

public interface FurnitureRepository extends JpaRepository<Furniture, Long> {
}
