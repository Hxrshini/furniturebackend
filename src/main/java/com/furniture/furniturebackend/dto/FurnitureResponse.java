package com.furniture.furniturebackend.dto;

public class FurnitureResponse {

    private Long id;
    private String name;
    private String category;
    private double price;
    private String description;
    private String imageUrl;

    // Constructor
    public FurnitureResponse(Long id, String name, String category,
                             double price, String description, String imageUrl) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    // Getters only (read-only)
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
