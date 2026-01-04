package com.furniture.furniturebackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furniture.furniturebackend.exception.ResourceNotFoundException;
import com.furniture.furniturebackend.model.Furniture;
import com.furniture.furniturebackend.repository.FurnitureRepository;
import com.furniture.furniturebackend.exception.ResourceNotFoundException;


@Service
public class FurnitureServiceImpl implements FurnitureService {

    @Autowired
    private FurnitureRepository furnitureRepository;

    @Override
    public List<Furniture> getAllFurniture() {
        return furnitureRepository.findAll();
    }

    @Override
    public Furniture getFurnitureById(Long id) {
        return furnitureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Furniture not found"));
    }

    @Override
    public Furniture addFurniture(Furniture furniture) {
        return furnitureRepository.save(furniture);
    }

    @Override
    public Furniture updateFurniture(Long id, Furniture furniture) {
        Furniture existing = getFurnitureById(id);

        existing.setName(furniture.getName());
        existing.setCategory(furniture.getCategory());
        existing.setPrice(furniture.getPrice());
        existing.setDescription(furniture.getDescription());
        existing.setImageUrl(furniture.getImageUrl());

        return furnitureRepository.save(existing);
    }

   @Override
public void deleteFurniture(Long id) {
    if (!furnitureRepository.existsById(id)) {
        throw new ResourceNotFoundException("Furniture not found with id " + id);
    }
    furnitureRepository.deleteById(id);
}

}
