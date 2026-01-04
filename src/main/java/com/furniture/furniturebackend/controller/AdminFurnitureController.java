package com.furniture.furniturebackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.furniture.furniturebackend.model.Furniture;
import com.furniture.furniturebackend.service.FurnitureService;

@RestController
@RequestMapping("/api/admin/furniture")
@CrossOrigin
public class AdminFurnitureController {

    @Autowired
    private FurnitureService furnitureService;

    @PostMapping
    public Furniture addFurniture(@RequestBody Furniture furniture) {
        return furnitureService.addFurniture(furniture);
    }

    @PutMapping("/{id}")
    public Furniture updateFurniture(@PathVariable Long id,
                                     @RequestBody Furniture furniture) {
        return furnitureService.updateFurniture(id, furniture);
    }

    @DeleteMapping("/{id}")
    public String deleteFurniture(@PathVariable Long id) {
        furnitureService.deleteFurniture(id);
        return "Furniture deleted successfully";
    }

    @GetMapping
    public List<Furniture> getAllFurniture() {
        return furnitureService.getAllFurniture();
    }
}
