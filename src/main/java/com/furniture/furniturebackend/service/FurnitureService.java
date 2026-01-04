package com.furniture.furniturebackend.service;

import java.util.List;
import com.furniture.furniturebackend.model.Furniture;

public interface FurnitureService {

    List<Furniture> getAllFurniture();

    Furniture getFurnitureById(Long id);

    Furniture addFurniture(Furniture furniture);

    Furniture updateFurniture(Long id, Furniture furniture);

    void deleteFurniture(Long id);
}
