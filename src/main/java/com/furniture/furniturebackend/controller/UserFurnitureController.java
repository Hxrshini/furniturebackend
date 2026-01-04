package com.furniture.furniturebackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.furniture.furniturebackend.model.Furniture;
import com.furniture.furniturebackend.service.FurnitureService;

@RestController
@RequestMapping("/api/user/furniture")
@CrossOrigin
public class UserFurnitureController {

    @Autowired
    private FurnitureService furnitureService;

    @GetMapping
    public List<Furniture> getAllFurniture() {
        return furnitureService.getAllFurniture();
    }

    @GetMapping("/{id}")
    public Furniture getFurnitureById(@PathVariable Long id) {
        return furnitureService.getFurnitureById(id);
    }
}
