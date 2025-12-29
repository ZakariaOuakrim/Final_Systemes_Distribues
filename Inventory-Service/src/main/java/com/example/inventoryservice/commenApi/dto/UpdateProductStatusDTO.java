package com.example.inventoryservice.commenApi.dto;


import com.example.inventoryservice.commenApi.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UpdateProductStatusDTO {
    private String productId;
    private ProductStatus status;
}