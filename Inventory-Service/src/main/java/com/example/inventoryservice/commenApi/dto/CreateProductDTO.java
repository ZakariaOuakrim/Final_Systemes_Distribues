package com.example.inventoryservice.commenApi.dto;

public record CreateProductDTO(
        String name,
        double price,
        int quantity,
        String categoryId
) {}