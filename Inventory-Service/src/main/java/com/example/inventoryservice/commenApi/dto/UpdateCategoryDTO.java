package com.example.inventoryservice.commenApi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UpdateCategoryDTO {
    private String categoryId;
    private String name;
    private String description;
}
