package com.example.inventoryservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class GetProductByIdQuery {
    private String productId;
}